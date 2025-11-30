package org.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.example.model.Sweet;
import org.example.model.User;
import org.example.service.SweetService;
import org.example.utils.SweetSaxHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@WebServlet(urlPatterns = { "/sweets/xml/download", "/sweets/xml/upload" })
@MultipartConfig
public class SweetXmlServlet extends HttpServlet {

    private final SweetService sweetService = new SweetService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("/sweets/xml/download".equals(req.getServletPath())) {
            try {
                List<Sweet> sweets = sweetService.getAllSweets();
                resp.setContentType("application/xml");
                resp.setHeader("Content-Disposition", "attachment; filename=\"sweets.xml\"");

                PrintWriter out = resp.getWriter();
                out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                out.println("<sweets>");
                for (Sweet sweet : sweets) {
                    out.println("  <sweet>");
                    out.println("    <name>" + escapeXml(sweet.getName()) + "</name>");
                    out.println("    <description>" + escapeXml(sweet.getDescription()) + "</description>");
                    out.println("    <price>" + sweet.getPrice() + "</price>");
                    out.println("  </sweet>");
                }
                out.println("</sweets>");
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("/sweets/xml/upload".equals(req.getServletPath())) {
            try {
                Part filePart = req.getPart("file");
                InputStream fileContent = filePart.getInputStream();

                SAXParserFactory factory = SAXParserFactory.newInstance();
                SAXParser saxParser = factory.newSAXParser();
                SweetSaxHandler handler = new SweetSaxHandler();
                saxParser.parse(new InputSource(fileContent), handler);

                List<Sweet> sweets = handler.getSweets();
                User user = (User) req.getSession().getAttribute("user");

                for (Sweet sweet : sweets) {
                    sweetService.createSweet(sweet, user.getId());
                }

                resp.sendRedirect(req.getContextPath() + "/sweets");

            } catch (ParserConfigurationException | SAXException | SQLException e) {
                throw new ServletException(e);
            }
        }
    }

    private String escapeXml(String input) {
        if (input == null)
            return "";
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
