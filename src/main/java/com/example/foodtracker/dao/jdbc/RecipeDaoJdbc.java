package com.example.foodtracker.dao.jdbc;

import com.example.foodtracker.db.ConnectionManager;
import com.example.foodtracker.model.Recipe;

import java.sql.*;
import java.util.*;

public class RecipeDaoJdbc {

  private Recipe mapRow(ResultSet rs) throws SQLException {
    Recipe r = new Recipe();
    r.setId(rs.getInt("id"));
    r.setOwnerId((Integer) rs.getObject("owner_id"));
    r.setName(rs.getString("name"));
    r.setDescription(rs.getString("description"));
    r.setPublic(rs.getBoolean("public"));
    return r;
  }

  private Map<Integer, Double> loadIngredientsById(Connection c, int recipeId) throws SQLException {
    Map<Integer, Double> map = new LinkedHashMap<>();
    String sql = "SELECT food_id, amount_g FROM recipe_ingredients WHERE recipe_id = ? ORDER BY food_id";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, recipeId);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          map.put(rs.getInt("food_id"), rs.getDouble("amount_g"));
        }
      }
    }
    return map;
  }

  private Map<String, Double> loadIngredientsByName(Connection c, int recipeId) throws SQLException {
    Map<String, Double> map = new LinkedHashMap<>();
    String sql =
            "SELECT f.name AS food_name, ri.amount_g " +
                    "FROM recipe_ingredients ri " +
                    "JOIN food_items f ON f.id = ri.food_id " +
                    "WHERE ri.recipe_id = ? " +
                    "ORDER BY f.name";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, recipeId);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          map.put(rs.getString("food_name"), rs.getDouble("amount_g"));
        }
      }
    }
    return map;
  }


  public List<Recipe> list(Integer ownerId, String q) {
    if (ownerId == null) ownerId = -1;

    StringBuilder sql = new StringBuilder(
            "SELECT id, owner_id, name, description, public " +
                    "FROM recipes WHERE (owner_id = ? OR public = true)"
    );
    boolean hasQ = (q != null && !q.isBlank());
    if (hasQ) {
      sql.append(" AND (LOWER(name) LIKE LOWER(?) OR LOWER(description) LIKE LOWER(?))");
    }
    sql.append(" ORDER BY id DESC");

    List<Recipe> res = new ArrayList<>();
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql.toString())) {

      int i = 1;
      ps.setInt(i++, ownerId);
      if (hasQ) {
        String like = "%" + q.trim() + "%";
        ps.setString(i++, like);
        ps.setString(i, like);
      }

      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Recipe r = mapRow(rs);
          r.setIngredients(loadIngredientsById(c, r.getId()));
          r.setIngredientNames(loadIngredientsByName(c, r.getId()));
          res.add(r);
        }
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return res;
  }

  public List<Recipe> listAll() {
    String sql = "SELECT id, owner_id, name, description, public FROM recipes ORDER BY id DESC";
    List<Recipe> res = new ArrayList<>();
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        Recipe r = mapRow(rs);
        r.setIngredients(loadIngredientsById(c, r.getId()));
        r.setIngredientNames(loadIngredientsByName(c, r.getId()));
        res.add(r);
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return res;
  }

  public Optional<Recipe> find(int id) {
    String sql = "SELECT id, owner_id, name, description, public FROM recipes WHERE id = ?";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          Recipe r = mapRow(rs);
          r.setIngredients(loadIngredientsById(c, r.getId()));
          r.setIngredientNames(loadIngredientsByName(c, r.getId()));
          return Optional.of(r);
        }
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return Optional.empty();
  }

  public int create(Recipe r) {
    String sql = "INSERT INTO recipes(owner_id, name, description, public) VALUES (?,?,?,?) RETURNING id";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setObject(1, r.getOwnerId());
      ps.setString(2, r.getName());
      ps.setString(3, r.getDescription());
      ps.setBoolean(4, r.getPublic());

      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          int id = rs.getInt(1);
          r.setId(id);

          Map<Integer, Double> ing = r.getIngredients();
          boolean empty = (ing == null || ing.isEmpty());

          if (empty) {
            Integer anyFoodId = getAnyFoodId(c);
            if (anyFoodId != null) {
              Map<Integer, Double> one = new LinkedHashMap<>();
              one.put(anyFoodId, 100.0);
              saveIngredients(c, id, one);
            }
          } else {
            saveIngredients(c, id, ing);
          }

          r.setIngredientNames(loadIngredientsByName(c, id));
          return id;
        }
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return 0;
  }

  public void update(Recipe r) {
    String sql = "UPDATE recipes SET name=?, description=?, public=? WHERE id=? AND owner_id=?";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, r.getName());
      ps.setString(2, r.getDescription());
      ps.setBoolean(3, r.getPublic());
      ps.setInt(4, r.getId());
      ps.setObject(5, r.getOwnerId());
      ps.executeUpdate();

      saveIngredients(c, r.getId(), r.getIngredients());
      r.setIngredientNames(loadIngredientsByName(c, r.getId()));
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void updateById(Recipe r) {
    String sql = "UPDATE recipes SET name=?, description=?, public=? WHERE id=?";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, r.getName());
      ps.setString(2, r.getDescription());
      ps.setBoolean(3, r.getPublic());
      ps.setInt(4, r.getId());
      ps.executeUpdate();

      saveIngredients(c, r.getId(), r.getIngredients());
      r.setIngredientNames(loadIngredientsByName(c, r.getId()));
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void delete(int id, int ownerId) {
    try (Connection c = ConnectionManager.getConnection()) {
      try (PreparedStatement ps = c.prepareStatement("DELETE FROM recipe_ingredients WHERE recipe_id=?")) {
        ps.setInt(1, id);
        ps.executeUpdate();
      }
      try (PreparedStatement ps = c.prepareStatement("DELETE FROM recipes WHERE id=? AND owner_id=?")) {
        ps.setInt(1, id);
        ps.setInt(2, ownerId);
        ps.executeUpdate();
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void deleteById(int id) {
    try (Connection c = ConnectionManager.getConnection()) {
      try (PreparedStatement ps = c.prepareStatement("DELETE FROM recipe_ingredients WHERE recipe_id=?")) {
        ps.setInt(1, id);
        ps.executeUpdate();
      }
      try (PreparedStatement ps = c.prepareStatement("DELETE FROM recipes WHERE id=?")) {
        ps.setInt(1, id);
        ps.executeUpdate();
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  private void saveIngredients(Connection c, int recipeId, Map<Integer, Double> ing) throws SQLException {
    try (PreparedStatement del = c.prepareStatement("DELETE FROM recipe_ingredients WHERE recipe_id = ?")) {
      del.setInt(1, recipeId);
      del.executeUpdate();
    }
    if (ing == null || ing.isEmpty()) return;

    String ins = "INSERT INTO recipe_ingredients(recipe_id, food_id, amount_g) VALUES (?,?,?)";
    try (PreparedStatement ps = c.prepareStatement(ins)) {
      for (Map.Entry<Integer, Double> e : ing.entrySet()) {
        ps.setInt(1, recipeId);
        ps.setInt(2, e.getKey());
        ps.setDouble(3, e.getValue());
        ps.addBatch();
      }
      ps.executeBatch();
    }
  }

  private Integer getAnyFoodId(Connection c) throws SQLException {
    try (PreparedStatement ps = c.prepareStatement("SELECT id FROM food_items ORDER BY id LIMIT 1")) {
      try (ResultSet rs = ps.executeQuery()) {
        return rs.next() ? rs.getInt(1) : null;
      }
    }
  }
}
