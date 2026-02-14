package com.example.foodtracker.dao;
import com.example.foodtracker.model.ConsumptionEntry;
import java.time.LocalDate;
import java.util.List;
public interface ConsumptionDao {
  List<ConsumptionEntry> listByDate(int userId, LocalDate date);
  int create(ConsumptionEntry e);
  void delete(int id, int userId);
}
