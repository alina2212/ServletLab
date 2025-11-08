package org.example.servlets;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.utils.Calculator;

import java.io.IOException;
import java.util.Properties;

@WebServlet("/sendEmail")
public class EmailServlet extends HttpServlet {
    private static final Logger logger = LogManager.getLogger(EmailServlet.class);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String numberStr = req.getParameter("number");
        int number = Integer.parseInt(numberStr);

        int result = Calculator.multiplyByTwo(number);

        String recipient = getServletContext().getInitParameter("emailRecipient");

        String host = System.getenv("SMTP_HOST");
        String port = System.getenv("SMTP_PORT");
        String username = System.getenv("SMTP_USER");
        String password = System.getenv("SMTP_PASS");

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);

        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
            message.setSubject("Number from Servlet");
            message.setText("Received number: " + number + "\nMultiplied by 2 = " + result);

            Transport.send(message);
            logger.info("Email sent to {}", recipient);

            resp.setContentType("text/plain");
            resp.getWriter().write("Email sent successfully!");
        } catch (MessagingException e) {
            logger.error("Failed to send email", e);
            resp.setContentType("text/plain");
            resp.getWriter().write("Failed to send email: " + e.getMessage());
        }
    }
}
