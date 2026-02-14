package com.example.foodtracker.model;
import java.time.LocalDate;
public class ConsumptionEntry {
  private int id; private int userId;
  private LocalDate entryDate;
  private String itemType;
  private int itemId;
  private double amountG;
  private String itemName;

  public String getItemName() { return itemName; }
  public void setItemName(String itemName) { this.itemName = itemName; }
  public int getId(){return id;} public void setId(int id){this.id=id;}
  public int getUserId(){return userId;} public void setUserId(int userId){this.userId=userId;}
  public LocalDate getEntryDate(){return entryDate;} public void setEntryDate(LocalDate d){this.entryDate=d;}
  public String getItemType(){return itemType;} public void setItemType(String t){this.itemType=t;}
  public int getItemId(){return itemId;} public void setItemId(int i){this.itemId=i;}
  public double getAmountG(){return amountG;} public void setAmountG(double a){this.amountG=a;}
}
