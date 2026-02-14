package com.example.foodtracker.listener;
import com.example.foodtracker.service.*;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {
  @Override public void contextInitialized(ServletContextEvent sce) {
    ServletContext ctx = sce.getServletContext();
    ctx.setAttribute("userService", new UserService());
    ctx.setAttribute("foodItemService", new FoodService());
    ctx.setAttribute("recipeService", new RecipeService());
    ctx.setAttribute("consumptionService", new ConsumptionService());
    System.out.println("FoodTracker initialized");

    try {
      com.example.foodtracker.dao.jdbc.UserDaoJdbc userDao = new com.example.foodtracker.dao.jdbc.UserDaoJdbc();
      java.util.Optional<com.example.foodtracker.model.User> existing = userDao.findByEmail("admin@y.ru");
      if (!existing.isPresent()) {
        com.example.foodtracker.model.User admin = new com.example.foodtracker.model.User();
        admin.setEmail("admin@y.ru");
        admin.setFullName("Administrator");
        admin.setRole("ADMIN");
        String hash = org.mindrot.jbcrypt.BCrypt.hashpw("admin123", org.mindrot.jbcrypt.BCrypt.gensalt());
        admin.setPasswordHash(hash);
        int id = userDao.create(admin);
        System.out.println("Seeded default admin with id=" + id);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
  @Override public void contextDestroyed(ServletContextEvent sce){
    System.out.println("🧹 FoodTracker stopped");
  }
}
