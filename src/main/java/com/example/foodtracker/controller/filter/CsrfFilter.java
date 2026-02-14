package com.example.foodtracker.controller.filter;
import javax.servlet.*; import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*; import java.io.IOException; import java.util.UUID;
@WebFilter("/*")
public class CsrfFilter implements Filter {
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest req = (HttpServletRequest)request; HttpServletResponse resp=(HttpServletResponse)response;
    HttpSession s = req.getSession(true);
    String token = (String)s.getAttribute("CSRF_TOKEN");
    if(token==null){ token=UUID.randomUUID().toString(); s.setAttribute("CSRF_TOKEN", token); }
    if("POST".equalsIgnoreCase(req.getMethod())){
      String ft = req.getParameter("csrfToken");
      if(ft==null || !ft.equals(token)){ resp.sendError(403,"Invalid CSRF token"); return; }
    }
    chain.doFilter(request,response);
  }
}
