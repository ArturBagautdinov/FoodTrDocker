package com.example.foodtracker.dao.jdbc;
import com.example.foodtracker.dao.FoodDao;
import com.example.foodtracker.db.ConnectionManager;
import com.example.foodtracker.model.FoodItem;
import java.sql.*; import java.util.*;
public class FoodDaoJdbc implements FoodDao {
  private FoodItem map(ResultSet rs) throws SQLException {
    FoodItem f = new FoodItem();
    f.setId(rs.getInt("id"));
    f.setOwnerId((Integer) rs.getObject("owner_id"));
    f.setName(rs.getString("name"));
    f.setCalories(rs.getInt("calories"));
    f.setProteinG(rs.getDouble("protein_g"));
    f.setFatG(rs.getDouble("fat_g"));
    f.setCarbsG(rs.getDouble("carbs_g"));
    f.setPublic(rs.getBoolean("is_public"));
    return f;
  }
  public List<FoodItem> listAllPublicOrOwned(Integer ownerId, String q){
    List<FoodItem> list = new ArrayList<>();
    String sql =
            "SELECT * FROM food_items " +
                    "WHERE (owner_id = ? OR is_public = TRUE) " +
                    "AND LOWER(name) LIKE LOWER(?) " +
                    "ORDER BY name";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, ownerId == null ? -1 : ownerId);
      ps.setString(2, "%" + (q == null ? "" : q) + "%");
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) list.add(map(rs));
      }
    } catch (Exception e) { throw new RuntimeException(e); }
    return list;
  }

  public Optional<FoodItem> findById(int id){
    String sql="SELECT * FROM food_items WHERE id=?";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setInt(1,id); try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return Optional.of(map(rs)); }
    } catch(Exception e){ throw new RuntimeException(e); }
    return Optional.empty();
  }
  public int create(FoodItem f){
    String sql="INSERT INTO food_items(owner_id,name,calories,protein_g,fat_g,carbs_g,is_public) VALUES (?,?,?,?,?,?,?) RETURNING id";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      if(f.getOwnerId()==null) ps.setNull(1,Types.INTEGER); else ps.setInt(1,f.getOwnerId());
      ps.setString(2,f.getName()); ps.setInt(3,f.getCalories()); ps.setDouble(4,f.getProteinG());
      ps.setDouble(5,f.getFatG()); ps.setDouble(6,f.getCarbsG()); ps.setBoolean(7,f.isPublic());
      try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return rs.getInt(1); }
    } catch(Exception e){ throw new RuntimeException(e); }
    return -1;
  }
  public void update(FoodItem f){
    String sql="UPDATE food_items SET name=?,calories=?,protein_g=?,fat_g=?,carbs_g=?,is_public=? WHERE id=?";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setString(1,f.getName()); ps.setInt(2,f.getCalories()); ps.setDouble(3,f.getProteinG());
      ps.setDouble(4,f.getFatG()); ps.setDouble(5,f.getCarbsG()); ps.setBoolean(6,f.isPublic());
      ps.setInt(7,f.getId()); ps.executeUpdate();
    } catch(Exception e){ throw new RuntimeException(e); }
  }
  public void delete(int id,int ownerId){
    String sql="DELETE FROM food_items WHERE id=? AND (owner_id=? OR ?=1)";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setInt(1,id); ps.setInt(2,ownerId); ps.setInt(3,0); ps.executeUpdate();
    } catch(Exception e){ throw new RuntimeException(e); }
  }

  public List<FoodItem> listAll() {
    List<FoodItem> list = new ArrayList<>();
    String sql = "SELECT * FROM food_items ORDER BY name";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) list.add(map(rs));
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
    return list;
  }

  @Override
  public void deleteById(int id){
    String sql = "DELETE FROM food_items WHERE id = ?";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      ps.executeUpdate();
    } catch (SQLException e) { throw new RuntimeException(e); }
  }

  public void updateById(FoodItem f) {
    String sql = "UPDATE food_items SET name=?, calories=?, protein_g=?, fat_g=?, carbs_g=?, is_public=? WHERE id=?";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, f.getName());
      ps.setInt(2, f.getCalories());
      ps.setDouble(3, f.getProteinG());
      ps.setDouble(4, f.getFatG());
      ps.setDouble(5, f.getCarbsG());
      ps.setBoolean(6, f.isPublic());
      ps.setInt(7, f.getId());
      ps.executeUpdate();
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }


}
