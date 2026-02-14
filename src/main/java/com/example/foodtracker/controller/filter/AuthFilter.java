package com.example.foodtracker.controller.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
          throws IOException, ServletException {

    HttpServletRequest req = (HttpServletRequest) request;
    HttpServletResponse resp = (HttpServletResponse) response;

    String path = req.getRequestURI().substring(req.getContextPath().length());
    boolean logged = req.getSession(false) != null && req.getSession(false).getAttribute("userId") != null;
    boolean open =
            path.equals("/") ||
                    path.equals("/home") ||
                    path.equals("/index.jsp") ||
                    path.startsWith("/auth") ||
                    path.startsWith("/assets/");

    if (!logged && !open) {
      resp.sendRedirect(req.getContextPath() + "/auth/login");
      return;
    }

    chain.doFilter(request, response);
  }
}
