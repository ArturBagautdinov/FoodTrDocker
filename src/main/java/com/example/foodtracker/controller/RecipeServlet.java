package com.example.foodtracker.controller;

import com.example.foodtracker.model.Recipe;
import com.example.foodtracker.model.FoodItem;
import com.example.foodtracker.service.RecipeService;
import com.example.foodtracker.service.FoodService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@WebServlet(name = "RecipeServlet", urlPatterns = {"/recipes/*"})
public class RecipeServlet extends HttpServlet {
  private final RecipeService recipeService = new RecipeService();
  private final FoodService foodService = new FoodService();

  private Integer paramInt(HttpServletRequest req, String name) {
    String v = req.getParameter(name);
    if (v == null || v.isBlank()) return null;
    try { return Integer.parseInt(v); } catch (NumberFormatException e) { return null; }
  }

  private boolean isAdmin(HttpServletRequest req) {
    return "ADMIN".equals(req.getSession().getAttribute("role"));
  }

  private boolean canModify(HttpServletRequest req, Integer ownerId) {
    if (isAdmin(req)) return true;
    Integer uid = (Integer) req.getSession().getAttribute("userId");
    return uid != null && ownerId != null && uid.equals(ownerId);
  }

  private void putFoodsForSelect(HttpServletRequest req, Integer userId) {
    List<FoodItem> foods = isAdmin(req) ? foodService.listAll()
            : foodService.list(userId, null);
    req.setAttribute("allFoods", foods);
  }

  private void redirectBack(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    String returnTo = req.getParameter("returnTo");
    String ctx = req.getContextPath();
    if (returnTo != null && returnTo.startsWith("/")) {
      resp.sendRedirect(ctx + returnTo);
    } else {
      resp.sendRedirect(ctx + (isAdmin(req) ? "/admin/recipes" : "/recipes/list"));
    }
  }

  private void denyAndListRecipes(HttpServletRequest req, HttpServletResponse resp, String message) throws ServletException, IOException {
    Integer userId = (Integer) req.getSession().getAttribute("userId");
    req.setAttribute("error", message);
    req.setAttribute("recipes", recipeService.list(userId, null));
    req.getRequestDispatcher("/WEB-INF/views/recipes/list.jsp").forward(req, resp);
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String p = req.getPathInfo();
    Integer userId = (Integer) req.getSession().getAttribute("userId");

    if (p == null || "/".equals(p) || "/list".equals(p)) {
      String q = req.getParameter("q");
      req.setAttribute("recipes", recipeService.list(userId, q));
      req.getRequestDispatcher("/WEB-INF/views/recipes/list.jsp").forward(req, resp);
      return;
    }

    if (p.startsWith("/edit")) {
      Integer id = paramInt(req, "id");
      if (id != null) {
        Optional<Recipe> opt = recipeService.find(id);
        if (opt.isEmpty()) { resp.sendError(404); return; }
        Recipe r = opt.get();
        if (!canModify(req, r.getOwnerId())) {
          denyAndListRecipes(req, resp, "У вас нет прав для редактирования этого рецепта.");
          return;
        }
        req.setAttribute("recipe", r);
      }
      putFoodsForSelect(req, userId);
      req.getRequestDispatcher("/WEB-INF/views/recipes/edit.jsp").forward(req, resp);
      return;
    }

    if (p.startsWith("/delete")) {
      Integer id = paramInt(req, "id");
      if (id == null) { resp.sendError(400, "Missing id"); return; }
      Optional<Recipe> opt = recipeService.find(id);
      if (opt.isEmpty()) { resp.sendError(404); return; }
      Recipe r = opt.get();

      if (!canModify(req, r.getOwnerId())) {
        denyAndListRecipes(req, resp, "У вас нет прав для удаления этого рецепта.");
        return;
      }

      if (isAdmin(req)) recipeService.deleteAsAdmin(id);
      else {
        Integer userIdNonNull = (Integer) req.getSession().getAttribute("userId");
        recipeService.delete(id, userIdNonNull);
      }
      redirectBack(req, resp);
      return;
    }

    resp.sendError(404);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String p = req.getPathInfo();
    Integer userId = (Integer) req.getSession().getAttribute("userId");

    if ("/delete".equals(p)) {
      Integer id = paramInt(req, "id");
      if (id == null) { resp.sendError(400, "Missing id"); return; }
      Optional<Recipe> opt = recipeService.find(id);
      if (opt.isEmpty()) { resp.sendError(404); return; }
      Recipe r = opt.get();

      if (!canModify(req, r.getOwnerId())) {
        denyAndListRecipes(req, resp, "У вас нет прав для удаления этого рецепта.");
        return;
      }

      if (isAdmin(req)) recipeService.deleteAsAdmin(id);
      else recipeService.delete(id, userId);

      redirectBack(req, resp);
      return;
    }

    if (p == null || "/save".equals(p) || "/edit".equals(p)) {
      Integer id = paramInt(req, "id");

      Recipe r = new Recipe();
      if (id != null) {
        Optional<Recipe> before = recipeService.find(id);
        if (before.isEmpty()) { resp.sendError(404); return; }
        if (!canModify(req, before.get().getOwnerId())) {
          denyAndListRecipes(req, resp, "У вас нет прав для изменения этого рецепта.");
          return;
        }
        r.setId(id);
        r.setOwnerId(before.get().getOwnerId());
      } else {
        r.setOwnerId(userId);
      }

      r.setName(req.getParameter("name"));
      r.setDescription(req.getParameter("description"));
      r.setPublic("on".equals(req.getParameter("isPublic")));

      List<FoodItem> foods = isAdmin(req) ? foodService.listAll() : foodService.list(userId, null);
      Map<String,Integer> nameToId = foods.stream()
              .collect(Collectors.toMap(
                      f -> f.getName().trim().toLowerCase(Locale.ROOT),
                      FoodItem::getId,
                      (a,b) -> a,
                      LinkedHashMap::new
              ));

      Map<Integer, Double> ing = new LinkedHashMap<>();
      String[] names = req.getParameterValues("ingredientFoodName");
      String[] grams = req.getParameterValues("ingredientAmountG");
      if (names != null && grams != null) {
        int n = Math.min(names.length, grams.length);
        for (int i = 0; i < n; i++) {
          String nm = names[i];
          String g = grams[i];
          if (nm == null || nm.isBlank() || g == null || g.isBlank()) continue;
          Integer foodId = nameToId.get(nm.trim().toLowerCase(Locale.ROOT));
          if (foodId == null) continue;
          try {
            double amount = Double.parseDouble(g.trim());
            if (amount > 0) ing.put(foodId, amount);
          } catch (NumberFormatException ignored) {}
        }
      }
      r.setIngredients(ing);

      if (r.getName() == null || r.getName().isBlank()) {
        req.setAttribute("error", "Название рецепта обязательно");
        req.setAttribute("recipe", r);
        putFoodsForSelect(req, userId);
        req.getRequestDispatcher("/WEB-INF/views/recipes/edit.jsp").forward(req, resp);
        return;
      }

      if (id == null) {
        recipeService.create(r);
      } else {
        if (isAdmin(req)) recipeService.updateById(r);
        else recipeService.update(r);
      }

      redirectBack(req, resp);
      return;
    }

    resp.sendError(404);
  }
}
