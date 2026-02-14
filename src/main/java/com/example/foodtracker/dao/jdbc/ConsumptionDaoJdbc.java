package com.example.foodtracker.dao.jdbc;
import com.example.foodtracker.dao.ConsumptionDao;
import com.example.foodtracker.db.ConnectionManager;
import com.example.foodtracker.model.ConsumptionEntry;
import java.sql.*;
import java.sql.Date;
import java.time.LocalDate; import java.util.*;

public class ConsumptionDaoJdbc implements ConsumptionDao {
  private ConsumptionEntry map(ResultSet rs) throws SQLException {
    ConsumptionEntry e = new ConsumptionEntry();
    e.setId(rs.getInt("id"));
    e.setUserId(rs.getInt("user_id"));
    e.setEntryDate(rs.getDate("entry_date").toLocalDate());
    e.setItemType(rs.getString("item_type"));
    e.setItemId(rs.getInt("item_id"));
    e.setAmountG(rs.getDouble("amount_g"));
    return e;
  }

  @Override
  public List<ConsumptionEntry> listByDate(int userId, LocalDate date) {
    String sql =
            "SELECT ce.id, ce.user_id, ce.entry_date, ce.item_type, ce.item_id, ce.amount_g, " +
                    "       COALESCE(f.name, r.name) AS item_name " +
                    "FROM consumption_entries ce " +
                    "LEFT JOIN food_items f   ON ce.item_type = 'FOOD'   AND f.id = ce.item_id " +
                    "LEFT JOIN recipes r ON ce.item_type = 'RECIPE' AND r.id = ce.item_id " +
                    "WHERE ce.user_id = ? AND ce.entry_date = ? " +
                    "ORDER BY ce.id DESC";

    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, userId);
      ps.setObject(2, date);
      try (ResultSet rs = ps.executeQuery()) {
        List<ConsumptionEntry> res = new ArrayList<>();
        while (rs.next()) {
          ConsumptionEntry e = new ConsumptionEntry();
          e.setId(rs.getInt("id"));
          e.setUserId(rs.getInt("user_id"));
          e.setEntryDate(rs.getObject("entry_date", LocalDate.class));
          e.setItemType(rs.getString("item_type"));
          e.setItemId(rs.getInt("item_id"));
          e.setAmountG(rs.getDouble("amount_g"));
          e.setItemName(rs.getString("item_name"));
          res.add(e);
        }
        return res;
      }
    } catch (SQLException ex) {
      throw new RuntimeException(ex);
    }
  }


  public int create(ConsumptionEntry e){
    String sql = "INSERT INTO consumption_entries(user_id,entry_date,item_type,item_id,amount_g) VALUES (?,?,?,?,?) RETURNING id";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setInt(1, e.getUserId());
      ps.setDate(2, Date.valueOf(e.getEntryDate()));
      ps.setString(3, e.getItemType());
      ps.setInt(4, e.getItemId());
      ps.setDouble(5, e.getAmountG());
      try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return rs.getInt(1); }
    } catch(Exception ex){ throw new RuntimeException(ex); }
    return -1;
  }

  public void delete(int id, int userId){
    String sql = "DELETE FROM consumption_entries WHERE id=? AND user_id=?";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setInt(1, id); ps.setInt(2, userId); ps.executeUpdate();
    } catch(Exception ex){ throw new RuntimeException(ex); }
  }
}
