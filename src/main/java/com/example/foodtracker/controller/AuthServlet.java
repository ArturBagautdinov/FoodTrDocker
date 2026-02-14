package com.example.foodtracker.controller;

import com.example.foodtracker.model.User;
import com.example.foodtracker.service.AuthService;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;


@WebServlet(name="AuthServlet", urlPatterns={"/auth/*"})
public class AuthServlet extends HttpServlet {
  private AuthService authService;

  @Override public void init(){ this.authService = new AuthService(); }

  @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
    String p=req.getPathInfo();
    if (p==null || "/login".equals(p)) {
      req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req,resp);
      return;
    } else if ("/register".equals(p)) {
      req.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(req,resp);
      return;
    } else if ("/logout".equals(p)) {
      req.getSession().invalidate();
      resp.sendRedirect(req.getContextPath()+"/auth/login");
      return;
    }
    resp.sendError(404);
  }

  @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
    String p=req.getPathInfo();

    if ("/login".equals(p)) {
      Optional<User> u = authService.authenticate(req.getParameter("email"), req.getParameter("password"));
      if (u.isPresent()) {
        HttpSession s=req.getSession(true);
        s.setAttribute("userId",   u.get().getId());
        s.setAttribute("fullName", u.get().getFullName());
        s.setAttribute("role",     u.get().getRole());

        String role = u.get().getRole();
        String target = "ADMIN".equals(role) ? "/admin/users" : "/dashboard";
        resp.sendRedirect(req.getContextPath() + target);
        return;
      } else {
        req.setAttribute("error","Неверная почта или пароль");
        req.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(req,resp);
        return;
      }
    } else if ("/register".equals(p)) {
      String email = req.getParameter("email");
      String fullName = req.getParameter("fullName");
      String password = req.getParameter("password");
      String gender = req.getParameter("gender");

      Optional<User> existing = authService.findByEmail(email);
      if (existing.isPresent()) {
        req.setAttribute("error", "Пользователь с таким email уже существует");
        req.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(req, resp);
        return;
      }

      User u = new User();
      u.setEmail(email);
      u.setFullName(fullName);
      u.setRole("USER");
      u.setGender(gender);

      int id = authService.register(u, password);
      if (id > 0) {
        resp.sendRedirect(req.getContextPath() + "/auth/login");
      } else {
        req.setAttribute("error", "Ошибка регистрации");
        req.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(req, resp);
      }
      return;
    }

    resp.sendError(404);
  }
}
