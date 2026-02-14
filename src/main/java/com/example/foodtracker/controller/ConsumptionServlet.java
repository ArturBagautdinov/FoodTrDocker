package com.example.foodtracker.controller;
import com.example.foodtracker.model.ConsumptionEntry; import com.example.foodtracker.service.ConsumptionService; import com.example.foodtracker.service.FoodService; import com.example.foodtracker.service.RecipeService;
import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*; import java.io.IOException; import java.time.LocalDate; import java.util.*;
@WebServlet(name="ConsumptionServlet", urlPatterns={"/consumption/*"})
public class ConsumptionServlet extends HttpServlet {
  private final ConsumptionService service = new ConsumptionService();
  private final FoodService foodService = new FoodService();
  private final RecipeService recipeService = new RecipeService();
  @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
    Integer userId=(Integer)req.getSession().getAttribute("userId");
    String p=req.getPathInfo();
    if(p==null || "/".equals(p) || "/list".equals(p)){
      LocalDate date = req.getParameter("date")==null? LocalDate.now() : LocalDate.parse(req.getParameter("date"));
      List<ConsumptionEntry> entries = service.listByDate(userId, date);
      Map<String,Double> totals = service.computeTotals(entries);
      req.setAttribute("date", date.toString());
      req.setAttribute("entries", entries);
      req.setAttribute("totals", totals);
      req.setAttribute("foods", foodService.list(userId, null));
      req.setAttribute("recipes", recipeService.list(userId, null));
      req.getRequestDispatcher("/WEB-INF/views/consumption/list.jsp").forward(req,resp);
    } else if(p.startsWith("/delete")){
      int id=Integer.parseInt(req.getParameter("id"));
      service.delete(id, userId);
      String date=req.getParameter("date");
      resp.sendRedirect(req.getContextPath()+"/consumption/list?date="+(date==null?"":date));
    } else resp.sendError(404);
  }
  @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
    Integer userId=(Integer)req.getSession().getAttribute("userId");
    LocalDate date = LocalDate.parse(req.getParameter("date"));
    String type = req.getParameter("itemType");
    int itemId = Integer.parseInt(req.getParameter("itemId"));
    double grams = Double.parseDouble(req.getParameter("amountG"));
    ConsumptionEntry e = new ConsumptionEntry();
    e.setUserId(userId); e.setEntryDate(date); e.setItemType(type); e.setItemId(itemId); e.setAmountG(grams);
    service.add(e);
    resp.sendRedirect(req.getContextPath()+"/consumption/list?date="+date);
  }
}
