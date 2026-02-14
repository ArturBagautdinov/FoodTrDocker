package com.example.foodtracker.service;
import com.example.foodtracker.dao.ConsumptionDao; import com.example.foodtracker.dao.jdbc.ConsumptionDaoJdbc;
import com.example.foodtracker.model.ConsumptionEntry;
import com.example.foodtracker.model.FoodItem;
import com.example.foodtracker.model.Recipe;
import java.time.LocalDate; import java.util.*;
public class ConsumptionService {
  private final ConsumptionDao dao = new ConsumptionDaoJdbc();
  private final FoodService foodService = new FoodService();
  private final RecipeService recipeService = new RecipeService();

  public List<ConsumptionEntry> listByDate(int userId, LocalDate date){ return dao.listByDate(userId, date); }
  public int add(ConsumptionEntry e){ return dao.create(e); }
  public void delete(int id, int userId){ dao.delete(id, userId); }

  public Map<String, Double> computeTotals(List<ConsumptionEntry> list){
    double kcal=0, p=0, f=0, c=0;
    for (ConsumptionEntry e : list) {
      double factor = e.getAmountG()/100.0;
      if ("FOOD".equals(e.getItemType())) {
        FoodItem fi = foodService.find(e.getItemId()).orElse(null);
        if (fi != null) {
          kcal += fi.getCalories() * factor;
          p += fi.getProteinG() * factor;
          f += fi.getFatG() * factor;
          c += fi.getCarbsG() * factor;
        }
      } else if ("RECIPE".equals(e.getItemType())) {
        Recipe r = recipeService.find(e.getItemId()).orElse(null);
        if (r != null) {
          double kcalR=0, pR=0, fR=0, cR=0;
          for (Map.Entry<Integer, Double> ing : r.getIngredients().entrySet()) {
            FoodItem fi = foodService.find(ing.getKey()).orElse(null);
            if (fi != null) {
              double f2 = ing.getValue()/100.0;
              kcalR += fi.getCalories()*f2;
              pR += fi.getProteinG()*f2;
              fR += fi.getFatG()*f2;
              cR += fi.getCarbsG()*f2;
            }
          }
          kcal += kcalR * factor; p += pR * factor; f += fR * factor; c += cR * factor;
        }
      }
    }
    Map<String,Double> map=new LinkedHashMap<>();
    map.put("calories", Math.round(kcal*10.0)/10.0);
    map.put("protein", Math.round(p*10.0)/10.0);
    map.put("fat", Math.round(f*10.0)/10.0);
    map.put("carbs", Math.round(c*10.0)/10.0);
    return map;
  }
}
