package com.example.foodtracker.model;
public class FoodItem {
  private int id;
  private Integer ownerId;
  private String name;
  private int calories;
  private double proteinG;
  private double fatG;
  private double carbsG;
  private boolean isPublic;

  public int getId(){return id;} public void setId(int id){this.id=id;}
  public Integer getOwnerId(){return ownerId;} public void setOwnerId(Integer o){this.ownerId=o;}
  public String getName(){return name;} public void setName(String n){this.name=n;}
  public int getCalories(){return calories;} public void setCalories(int c){this.calories=c;}
  public double getProteinG(){return proteinG;} public void setProteinG(double v){this.proteinG=v;}
  public double getFatG(){return fatG;} public void setFatG(double v){this.fatG=v;}
  public double getCarbsG(){return carbsG;} public void setCarbsG(double v){this.carbsG=v;}
  public boolean isPublic(){return isPublic;} public void setPublic(boolean v){this.isPublic=v;}
}
