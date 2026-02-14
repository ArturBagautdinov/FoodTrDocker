// src/main/java/com/example/foodtracker/dao/RecipeDao.java
package com.example.foodtracker.dao;

import com.example.foodtracker.model.Recipe;

import java.util.List;
import java.util.Optional;

public interface RecipeDao {
  List<Recipe> list(Integer ownerId, String q);
  List<Recipe> listAll();
  Optional<Recipe> find(int id);
  int create(Recipe r);
  void update(Recipe r);
  void updateById(Recipe r);
  void delete(int id, int ownerId);
  void deleteById(int id);
}
