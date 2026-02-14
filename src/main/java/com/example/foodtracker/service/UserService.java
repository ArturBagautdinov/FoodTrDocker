package com.example.foodtracker.service;
import com.example.foodtracker.dao.UserDao; import com.example.foodtracker.dao.jdbc.UserDaoJdbc;
import com.example.foodtracker.model.User; import java.util.*;
public class UserService {
    private final UserDao userDao = new UserDaoJdbc();
    public Optional<User> findById(int id){ return userDao.findById(id); }
    public Optional<User> findByEmail(String email){ return userDao.findByEmail(email); }
    public List<User> list(){ return userDao.listAll(); }
    public void updateRole(int id,String role){ userDao.updateRole(id, role); }
    public void updateMetrics(int userId, String gender, Integer age, Integer heightCm, Double weightKg, String activityLevel) {
        userDao.updateMetrics(userId, gender, age, heightCm, weightKg, activityLevel);
    }

}