package com.example.foodtracker.controller;

import com.example.foodtracker.model.FoodItem;
import com.example.foodtracker.service.FoodService;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet(name="FoodServlet", urlPatterns={"/foods/*"})
public class FoodServlet extends HttpServlet {
    private final FoodService foodService = new FoodService();

    private Integer paramInt(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        if (v == null || v.isBlank()) return null;
        try { return Integer.parseInt(v); } catch (NumberFormatException e) { return null; }
    }
    private Double paramDouble(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        if (v == null || v.isBlank()) return null;
        try { return Double.parseDouble(v); } catch (NumberFormatException e) { return null; }
    }
    private boolean isAdmin(HttpServletRequest req) {
        return "ADMIN".equals(req.getSession().getAttribute("role"));
    }
    private boolean canModify(HttpServletRequest req, Integer ownerId) {
        if (isAdmin(req)) return true;
        Integer uid = (Integer) req.getSession().getAttribute("userId");
        return uid != null && ownerId != null && uid.equals(ownerId);
    }
    private void redirectBack(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String returnTo = req.getParameter("returnTo");
        String ctx = req.getContextPath();
        if (returnTo != null && returnTo.startsWith("/")) {
            resp.sendRedirect(ctx + returnTo);
        } else {
            resp.sendRedirect(ctx + (isAdmin(req) ? "/admin/foods" : "/foods/list"));
        }
    }
    private void denyAndListFoods(HttpServletRequest req, HttpServletResponse resp, String message) throws ServletException, IOException {
        Integer userId = (Integer) req.getSession().getAttribute("userId");
        req.setAttribute("error", message);
        req.setAttribute("foods", foodService.list(userId, null));
        req.getRequestDispatcher("/WEB-INF/views/foods/list.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String p = req.getPathInfo();
        Integer userId = (Integer) req.getSession().getAttribute("userId");

        if (p == null || "/".equals(p) || "/list".equals(p)) {
            String q = req.getParameter("q");
            req.setAttribute("foods", foodService.list(userId, q));
            req.getRequestDispatcher("/WEB-INF/views/foods/list.jsp").forward(req, resp);
            return;
        }

        if (p.startsWith("/edit")) {
            Integer id = paramInt(req, "id");
            if (id != null) {
                Optional<FoodItem> opt = foodService.find(id);
                if (opt.isEmpty()) { resp.sendError(404); return; }
                FoodItem f = opt.get();
                if (!canModify(req, f.getOwnerId())) {
                    denyAndListFoods(req, resp, "У вас нет прав для редактирования этого продукта.");
                    return;
                }
                req.setAttribute("food", f);
            }
            req.getRequestDispatcher("/WEB-INF/views/foods/edit.jsp").forward(req, resp);
            return;
        }

        if (p.startsWith("/delete")) {
            Integer id = paramInt(req, "id");
            if (id == null) { resp.sendError(400, "Missing id"); return; }

            Optional<FoodItem> opt = foodService.find(id);
            if (opt.isEmpty()) { resp.sendError(404); return; }
            FoodItem f = opt.get();
            if (!canModify(req, f.getOwnerId())) {
                denyAndListFoods(req, resp, "У вас нет прав для удаления этого продукта.");
                return;
            }

            if (isAdmin(req)) foodService.deleteAsAdmin(id);
            else {
                Integer uid = (Integer) req.getSession().getAttribute("userId");
                foodService.delete(id, uid);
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

            Optional<FoodItem> opt = foodService.find(id);
            if (opt.isEmpty()) { resp.sendError(404); return; }
            FoodItem f = opt.get();
            if (!canModify(req, f.getOwnerId())) {
                denyAndListFoods(req, resp, "У вас нет прав для удаления этого продукта.");
                return;
            }

            if (isAdmin(req)) foodService.deleteAsAdmin(id);
            else foodService.delete(id, userId);

            redirectBack(req, resp);
            return;
        }

        Integer id = paramInt(req, "id");
        FoodItem f = new FoodItem();

        if (id != null) {
            Optional<FoodItem> before = foodService.find(id);
            if (before.isEmpty()) { resp.sendError(404); return; }
            if (!canModify(req, before.get().getOwnerId())) {
                denyAndListFoods(req, resp, "У вас нет прав для изменения этого продукта.");
                return;
            }
            f.setId(id);
            f.setOwnerId(before.get().getOwnerId());
        } else {
            f.setOwnerId(userId);
        }

        f.setName(req.getParameter("name"));

        Integer calories = paramInt(req, "calories");
        Double proteinG  = paramDouble(req, "proteinG");
        Double fatG      = paramDouble(req, "fatG");
        Double carbsG    = paramDouble(req, "carbsG");

        if (calories == null || proteinG == null || fatG == null || carbsG == null) {
            req.setAttribute("error", "Заполните все числовые поля");
            req.setAttribute("food", f);
            req.getRequestDispatcher("/WEB-INF/views/foods/edit.jsp").forward(req, resp);
            return;
        }

        f.setCalories(calories);
        f.setProteinG(proteinG);
        f.setFatG(fatG);
        f.setCarbsG(carbsG);
        f.setPublic("on".equals(req.getParameter("isPublic")));

        if (id == null) {
            foodService.create(f);
        } else {
            if (isAdmin(req)) foodService.updateById(f);
            else foodService.update(f);
        }

        redirectBack(req, resp);
    }
}
