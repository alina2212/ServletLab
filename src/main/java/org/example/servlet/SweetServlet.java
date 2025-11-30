package org.example.servlet;

import org.example.model.Sweet;
import org.example.model.User;
import org.example.service.SweetService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@WebServlet(urlPatterns = { "/sweets", "/sweets/create", "/sweets/edit", "/sweets/delete" })
public class SweetServlet extends HttpServlet {

    private final SweetService sweetService = new SweetService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        try {
            if ("/sweets".equals(path)) {
                String pageParam = req.getParameter("page");
                String sizeParam = req.getParameter("size");

                if (pageParam != null && sizeParam != null) {
                    int page = Integer.parseInt(pageParam);
                    int size = Integer.parseInt(sizeParam);
                    List<Sweet> sweets = sweetService.getSweets(page, size);

                    resp.setContentType("application/json");
                    resp.setCharacterEncoding("UTF-8");
                    new com.google.gson.Gson().toJson(sweets, resp.getWriter());
                } else {
                    List<Sweet> sweets = sweetService.getSweets(1, 10); // Initial load
                    req.setAttribute("sweets", sweets);
                    req.getRequestDispatcher("/WEB-INF/jsp/sweets/list.jsp").forward(req, resp);
                }
            } else if ("/sweets/create".equals(path)) {
                req.getRequestDispatcher("/WEB-INF/jsp/sweets/form.jsp").forward(req, resp);
            } else if ("/sweets/edit".equals(path)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Optional<Sweet> sweet = sweetService.getSweetById(id);
                if (sweet.isPresent()) {
                    req.setAttribute("sweet", sweet.get());
                    req.getRequestDispatcher("/WEB-INF/jsp/sweets/form.jsp").forward(req, resp);
                } else {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        try {
            if ("/sweets/create".equals(path)) {
                String name = req.getParameter("name");
                String description = req.getParameter("description");
                BigDecimal price = new BigDecimal(req.getParameter("price"));

                Sweet sweet = new Sweet(name, description, price);
                sweetService.createSweet(sweet, user.getId());

                resp.sendRedirect(req.getContextPath() + "/sweets");
            } else if ("/sweets/edit".equals(path)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String name = req.getParameter("name");
                String description = req.getParameter("description");
                BigDecimal price = new BigDecimal(req.getParameter("price"));

                Sweet sweet = new Sweet(id, name, description, price);
                sweetService.updateSweet(sweet, user.getId());

                resp.sendRedirect(req.getContextPath() + "/sweets");
            } else if ("/sweets/delete".equals(path)) {
                int id = Integer.parseInt(req.getParameter("id"));
                sweetService.deleteSweet(id, user.getId());
                resp.sendRedirect(req.getContextPath() + "/sweets");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
