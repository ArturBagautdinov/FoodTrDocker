package com.example.foodtracker.controller;

import com.example.foodtracker.model.User;
import com.example.foodtracker.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet(name = "DashboardServlet", urlPatterns = {"/dashboard"})
public class DashboardServlet extends HttpServlet {

  private final UserService userService = new UserService();

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    HttpSession s = req.getSession(false);
    Integer userId = s == null ? null : (Integer) s.getAttribute("userId");
    if (userId == null) {
      resp.sendRedirect(req.getContextPath() + "/auth/login");
      return;
    }

    String gender = null;
    Integer age = null, height = null;
    Double weight = null;
    String activity = null;

    Optional<User> uOpt = userService.findById(userId);
    if (uOpt.isPresent()) {
      User u = uOpt.get();
      gender   = u.getGender();
      age      = u.getAge();
      height   = u.getHeightCm();
      weight   = u.getWeightKg();
      activity = u.getActivityLevel();
    }

    if (gender == null && age == null && height == null && weight == null) {
      gender = "M";
      age    = 25;
      height = 170;
      weight = 70.0;
    }
    if (activity == null || activity.isBlank()) {
      activity = "1.55";
    }

    req.setAttribute("d_gender", gender);
    req.setAttribute("d_age",    age);
    req.setAttribute("d_height", height);
    req.setAttribute("d_weight", weight);
    req.setAttribute("d_activity", activity);

    HttpSession sess = req.getSession();
    sess.setAttribute("dn_sex", gender);
    if (age    != null) sess.setAttribute("dn_age",    String.valueOf(age));
    if (height != null) sess.setAttribute("dn_height", String.valueOf(height));
    if (weight != null) sess.setAttribute("dn_weight", String.valueOf(weight));
    sess.setAttribute("dn_activity", activity);

    req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    HttpSession s = req.getSession(false);
    Integer userId = s == null ? null : (Integer) s.getAttribute("userId");
    if (userId == null) {
      resp.sendRedirect(req.getContextPath() + "/auth/login");
      return;
    }

    String gender = req.getParameter("gender");
    Integer age   = parseIntOrNull(req.getParameter("age"));
    Integer height= parseIntOrNull(req.getParameter("height"));
    Double  weight= parseDoubleOrNull(req.getParameter("weight"));
    String activity = req.getParameter("activityLevel");

    userService.updateMetrics(userId, gender, age, height, weight, activity);

    HttpSession sess = req.getSession();
    if (gender   != null) sess.setAttribute("dn_sex", gender);
    if (age      != null) sess.setAttribute("dn_age", String.valueOf(age));
    if (height   != null) sess.setAttribute("dn_height", String.valueOf(height));
    if (weight   != null) sess.setAttribute("dn_weight", String.valueOf(weight));
    if (activity != null && !activity.isBlank()) sess.setAttribute("dn_activity", activity);

    resp.sendRedirect(req.getContextPath() + "/dashboard");
  }

  private Integer parseIntOrNull(String s) {
    try { return (s == null || s.isBlank()) ? null : Integer.valueOf(s.trim()); }
    catch (Exception ignore) { return null; }
  }

  private Double parseDoubleOrNull(String s) {
    try { return (s == null || s.isBlank()) ? null : Double.valueOf(s.trim()); }
    catch (Exception ignore) { return null; }
  }
}
