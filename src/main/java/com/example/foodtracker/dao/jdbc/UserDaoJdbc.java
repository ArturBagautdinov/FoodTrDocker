package com.example.foodtracker.dao.jdbc;
import com.example.foodtracker.dao.UserDao;
import com.example.foodtracker.db.ConnectionManager;
import com.example.foodtracker.model.User;
import java.sql.*; import java.util.*;
public class UserDaoJdbc implements UserDao {
  private User map(ResultSet rs) throws SQLException {
    User u=new User();
    u.setId(rs.getInt("id"));
    u.setEmail(rs.getString("email"));
    u.setPasswordHash(rs.getString("password_hash"));
    u.setFullName(rs.getString("full_name"));
    u.setRole(rs.getString("role"));
    String g = rs.getString("gender");
    u.setGender(g != null && !g.isEmpty() ? g : null);
    int age = rs.getInt("age");
    u.setAge(rs.wasNull() ? null : age);
    int h   = rs.getInt("height_cm");
    u.setHeightCm(rs.wasNull() ? null : h);
    double w= rs.getDouble("weight_kg");
    u.setWeightKg(rs.wasNull() ? null : w);
    u.setActivityLevel(rs.getString("activity_level"));
    return u;
  }
  public Optional<User> findByEmail(String email){
    String sql="SELECT * FROM users WHERE email=?";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setString(1,email); try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return Optional.of(map(rs)); }
    }catch(Exception e){ throw new RuntimeException(e); }
    return Optional.empty();
  }
  public Optional<User> findById(int id){
    String sql="SELECT * FROM users WHERE id=?";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setInt(1,id); try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return Optional.of(map(rs)); }
    }catch(Exception e){ throw new RuntimeException(e); }
    return Optional.empty();
  }
  public List<User> listAll(){
    String sql="SELECT * FROM users ORDER BY id";
    List<User> list=new ArrayList<>();
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()){
      while(rs.next()) list.add(map(rs));
    }catch(Exception e){ throw new RuntimeException(e); }
    return list;
  }
  public int create(User u){
    String sql="INSERT INTO users(email,password_hash,full_name,role) VALUES (?,?,?,?) RETURNING id";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setString(1,u.getEmail()); ps.setString(2,u.getPasswordHash()); ps.setString(3,u.getFullName()); ps.setString(4,u.getRole());
      try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return rs.getInt(1); }
    }catch(Exception e){ throw new RuntimeException(e); }
    return -1;
  }
  public void updateRole(int id,String role){
    String sql="UPDATE users SET role=? WHERE id=?";
    try(Connection c=ConnectionManager.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
      ps.setString(1,role); ps.setInt(2,id); ps.executeUpdate();
    }catch(Exception e){ throw new RuntimeException(e); }
  }


  public void updateMetrics(int userId, String gender, Integer age, Integer heightCm, Double weightKg, String activityLevel) {
    String sql = "UPDATE users SET gender=?, age=?, height_cm=?, weight_kg=?, activity_level=? WHERE id=?";
    try (Connection c = ConnectionManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      if (gender == null) ps.setNull(1, Types.VARCHAR); else ps.setString(1, gender);
      if (age == null)    ps.setNull(2, Types.INTEGER); else ps.setInt(2, age);
      if (heightCm == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, heightCm);
      if (weightKg == null) ps.setNull(4, Types.NUMERIC); else ps.setDouble(4, weightKg);
      if (activityLevel == null || activityLevel.isBlank()) ps.setNull(5, Types.VARCHAR); else ps.setString(5, activityLevel);
      ps.setInt(6, userId);
      ps.executeUpdate();
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

}
