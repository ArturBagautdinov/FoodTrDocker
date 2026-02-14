package com.example.foodtracker.dao;
import com.example.foodtracker.model.FoodItem;
import java.util.List; import java.util.Optional;
public interface FoodDao {
  List<FoodItem> listAllPublicOrOwned(Integer ownerId, String q);
  Optional<FoodItem> findById(int id);
  int create(FoodItem f);
  void update(FoodItem f);
  void delete(int id, int ownerId);
  List<FoodItem> listAll();
  void deleteById(int id);
  void updateById(FoodItem f);
}
