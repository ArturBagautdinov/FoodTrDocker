package com.example.foodtracker.model;

public class User {
  private int id;
  private String email;
  private String fullName;
  private String role;
  private String passwordHash;
  private String gender;
  private Integer age;
  private Integer heightCm;
  private Double weightKg;
  private String activityLevel;


  public String getActivityLevel() { return activityLevel; }
  public void setActivityLevel(String activityLevel) { this.activityLevel = activityLevel; }
  public int getId(){ return id; }
  public void setId(int id){ this.id = id; }
  public String getEmail(){ return email; }
  public void setEmail(String email){ this.email = email; }
  public String getFullName(){ return fullName; }
  public void setFullName(String fullName){ this.fullName = fullName; }
  public String getRole(){ return role; }
  public void setRole(String role){ this.role = role; }
  public String getPasswordHash(){ return passwordHash; }
  public void setPasswordHash(String passwordHash){ this.passwordHash = passwordHash; }
  public String getGender(){ return gender; }
  public void setGender(String gender){ this.gender = gender; }
  public Integer getAge(){ return age; }
  public void setAge(Integer age){ this.age = age; }
  public Integer getHeightCm(){ return heightCm; }
  public void setHeightCm(Integer heightCm){ this.heightCm = heightCm; }
  public Double getWeightKg(){ return weightKg; }
  public void setWeightKg(Double weightKg){ this.weightKg = weightKg; }
}
