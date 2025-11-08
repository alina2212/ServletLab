package org.example.servlets;

import org.example.utils.Calculator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@WebServlet("/multiply")
public class MultiplyServlet extends HttpServlet {
    private static final Logger logger = LogManager.getLogger(MultiplyServlet.class);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String numberStr = req.getParameter("number");
        int number = Integer.parseInt(numberStr);

        int result = Calculator.multiplyByTwo(number);

        logger.info("Number {} received, multiplied by 2 = {}", number, result);

        req.setAttribute("result", String.valueOf(result));
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
