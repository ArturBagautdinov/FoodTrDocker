package com.example.foodtracker.service;
import com.example.foodtracker.dao.FoodDao;
import com.example.foodtracker.dao.jdbc.FoodDaoJdbc;
import com.example.foodtracker.model.FoodItem;
import java.util.*;
public class FoodService {
  private final FoodDao foodDao = new FoodDaoJdbc();
  public List<FoodItem> list(Integer ownerId,String q){ return foodDao.listAllPublicOrOwned(ownerId,q); }
  public Optional<FoodItem> find(int id){ return foodDao.findById(id); }
  public int create(FoodItem f){ return foodDao.create(f); }
  public void update(FoodItem f){ foodDao.update(f); }
  public void delete(int id,int ownerId){ foodDao.delete(id,ownerId); }
  public List<FoodItem> listAll(){
    return foodDao.listAll();
  }
  public void deleteAsAdmin(int id) {
    foodDao.deleteById(id);
  }
  public void updateById(FoodItem f) {
    foodDao.updateById(f);
  }

}
