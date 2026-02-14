package com.example.foodtracker.service;

import com.example.foodtracker.dao.jdbc.RecipeDaoJdbc;
import com.example.foodtracker.model.Recipe;

import java.util.List;
import java.util.Optional;

public class RecipeService {
  private final RecipeDaoJdbc dao = new RecipeDaoJdbc();

  public List<Recipe> list(Integer ownerId, String q){ return dao.list(ownerId, q); }
  public List<Recipe> listAll(){ return dao.listAll(); }
  public Optional<Recipe> find(int id){ return dao.find(id); }
  public int create(Recipe r){ return dao.create(r); }
  public void update(Recipe r){ dao.update(r); }
  public void updateById(Recipe r){ dao.updateById(r); }
  public void delete(int id, int ownerId){ dao.delete(id, ownerId); }
  public void deleteAsAdmin(int id){ dao.deleteById(id); }
}
