package com.example.foodtracker.controller;
import com.example.foodtracker.service.UserService; import com.example.foodtracker.service.FoodService; import com.example.foodtracker.service.RecipeService;

import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*; import java.io.IOException;
@WebServlet(name="AdminServlet", urlPatterns={"/admin/*"})
public class AdminServlet extends HttpServlet {
  private final UserService userService = new UserService();
  private final FoodService foodService = new FoodService();
  private final RecipeService recipeService = new RecipeService();
  @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
    String p = req.getPathInfo();
    if(p==null || "/users".equals(p)){
      req.setAttribute("users", userService.list());
      req.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(req,resp);
      return;
    } else if("/foods".equals(p)){
      req.setAttribute("foods", foodService.listAll());
      req.getRequestDispatcher("/WEB-INF/views/admin/foods.jsp").forward(req, resp);
      return;

    } else if ("/recipes".equals(p)) {
      req.setAttribute("recipes", recipeService.listAll());
      req.getRequestDispatcher("/WEB-INF/views/admin/recipes.jsp").forward(req, resp);
      return;
    } else resp.sendError(404);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String p = req.getPathInfo();
    if ("/setRole".equals(p)) {
      int id = Integer.parseInt(req.getParameter("id"));
      String role = req.getParameter("role");
      userService.updateRole(id, role);
      Object sid = req.getSession().getAttribute("userId");
      if (sid instanceof Integer && ((Integer) sid) == id) {
        req.getSession().setAttribute("role", role);
      }
      resp.sendRedirect(req.getContextPath() + "/admin/users");
      return;
    }
    resp.sendError(404);
  }
}
