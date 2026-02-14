package com.example.foodtracker.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Recipe {
  private int id;
  private Integer ownerId;
  private String name;
  private String description;
  private Map<Integer, Double> ingredients = new LinkedHashMap<>();
  private Map<String, Double> ingredientNames = new LinkedHashMap<>();
  private boolean isPublic;

  public int getId(){ return id; }
  public void setId(int id){ this.id = id; }
  public Integer getOwnerId(){ return ownerId; }
  public void setOwnerId(Integer o){ this.ownerId = o; }
  public String getName(){ return name; }
  public void setName(String n){ this.name = n; }
  public String getDescription(){ return description; }
  public void setDescription(String d){ this.description = d; }
  public Map<Integer, Double> getIngredients(){ return ingredients; }
  public void setIngredients(Map<Integer, Double> m){ this.ingredients = m; }
  public Map<String, Double> getIngredientNames(){ return ingredientNames; }
  public void setIngredientNames(Map<String, Double> m){ this.ingredientNames = m; }
  public boolean getPublic(){ return isPublic; }
  public void setPublic(boolean v){ this.isPublic = v; }
}
