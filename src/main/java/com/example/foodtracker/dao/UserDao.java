package com.example.foodtracker.dao;
import com.example.foodtracker.model.User; import java.util.*;
public interface UserDao {
  Optional<User> findByEmail(String email);
  Optional<User> findById(int id);
  List<User> listAll();
  int create(User u);
  void updateRole(int id, String role);
  void updateMetrics(int userId, String gender, Integer age, Integer heightCm, Double weightKg, String activityLevel);
}