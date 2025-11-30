package org.example.servlet;

import org.example.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(urlPatterns = { "/forgot-password", "/reset-password" })
public class ForgotPasswordServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        if ("/forgot-password".equals(path)) {
            req.getRequestDispatcher("/WEB-INF/jsp/auth/forgot_password.jsp").forward(req, resp);
        } else if ("/reset-password".equals(path)) {
            String token = req.getParameter("token");
            req.setAttribute("token", token);
            req.getRequestDispatcher("/WEB-INF/jsp/auth/reset_password.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        try {
            if ("/forgot-password".equals(path)) {
                String email = req.getParameter("email");
                userService.initiatePasswordReset(email);
                req.setAttribute("message", "If an account exists with that email, a reset link has been sent.");
                req.getRequestDispatcher("/WEB-INF/jsp/auth/forgot_password.jsp").forward(req, resp);
            } else if ("/reset-password".equals(path)) {
                String token = req.getParameter("token");
                String password = req.getParameter("password");
                String confirmPassword = req.getParameter("confirmPassword");

                if (!password.equals(confirmPassword)) {
                    req.setAttribute("error", "Passwords do not match");
                    req.setAttribute("token", token);
                    req.getRequestDispatcher("/WEB-INF/jsp/auth/reset_password.jsp").forward(req, resp);
                    return;
                }

                if (userService.resetPassword(token, password)) {
                    req.setAttribute("message", "Password reset successfully! Please login.");
                    req.getRequestDispatcher("/WEB-INF/jsp/auth/login.jsp").forward(req, resp);
                } else {
                    req.setAttribute("error", "Invalid or expired reset token.");
                    req.getRequestDispatcher("/WEB-INF/jsp/auth/login.jsp").forward(req, resp);
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
