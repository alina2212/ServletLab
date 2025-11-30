package org.example.service;

import org.example.dao.TokenDAO;
import org.example.dao.UserDAO;
import org.example.model.User;
import org.example.model.VerificationToken;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import java.util.UUID;

public class UserService {

    private final UserDAO userDAO = new UserDAO();
    private final TokenDAO tokenDAO = new TokenDAO();
    private final EmailService emailService = new EmailService();

    public void register(String email, String password, String avatarPath) throws SQLException {
        if (userDAO.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = new User(email, hashedPassword, "USER");
        user.setAvatarPath(avatarPath);

        User savedUser = userDAO.save(user);

        // Generate verification token
        String token = UUID.randomUUID().toString();
        Timestamp expiry = new Timestamp(System.currentTimeMillis() + 24 * 60 * 60 * 1000); // 24 hours
        VerificationToken verificationToken = new VerificationToken(savedUser.getId(), token, expiry,
                "EMAIL_VERIFICATION");

        tokenDAO.save(verificationToken);
        emailService.sendVerificationEmail(email, token);
    }

    public User login(String email, String password) throws SQLException {
        Optional<User> userOpt = userDAO.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (BCrypt.checkpw(password, user.getPasswordHash())) {
                if (!user.isVerified()) {
                    throw new IllegalStateException("Account not verified");
                }
                return user;
            }
        }
        return null;
    }

    public boolean verifyEmail(String token) throws SQLException {
        Optional<VerificationToken> tokenOpt = tokenDAO.findByToken(token);
        if (tokenOpt.isPresent()) {
            VerificationToken vt = tokenOpt.get();
            if (vt.getType().equals("EMAIL_VERIFICATION")
                    && vt.getExpiryDate().after(new Timestamp(System.currentTimeMillis()))) {
                Optional<User> userOpt = userDAO.findById(vt.getUserId());
                if (userOpt.isPresent()) {
                    User user = userOpt.get();
                    user.setVerified(true);
                    userDAO.update(user);
                    tokenDAO.deleteByUserIdAndType(user.getId(), "EMAIL_VERIFICATION");
                    return true;
                }
            }
        }
        return false;
    }

    public void initiatePasswordReset(String email) throws SQLException {
        Optional<User> userOpt = userDAO.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            String token = UUID.randomUUID().toString();
            Timestamp expiry = new Timestamp(System.currentTimeMillis() + 1 * 60 * 60 * 1000); // 1 hour
            VerificationToken resetToken = new VerificationToken(user.getId(), token, expiry, "PASSWORD_RESET");

            // Clean up old tokens
            tokenDAO.deleteByUserIdAndType(user.getId(), "PASSWORD_RESET");
            tokenDAO.save(resetToken);

            emailService.sendPasswordResetEmail(email, token);
        }
    }

    public boolean resetPassword(String token, String newPassword) throws SQLException {
        Optional<VerificationToken> tokenOpt = tokenDAO.findByToken(token);
        if (tokenOpt.isPresent()) {
            VerificationToken vt = tokenOpt.get();
            if (vt.getType().equals("PASSWORD_RESET")
                    && vt.getExpiryDate().after(new Timestamp(System.currentTimeMillis()))) {
                Optional<User> userOpt = userDAO.findById(vt.getUserId());
                if (userOpt.isPresent()) {
                    User user = userOpt.get();
                    user.setPasswordHash(BCrypt.hashpw(newPassword, BCrypt.gensalt()));
                    userDAO.update(user);
                    tokenDAO.deleteByUserIdAndType(user.getId(), "PASSWORD_RESET");
                    return true;
                }
            }
        }
        return false;
    }

    public void updateAvatar(int userId, String avatarPath) throws SQLException {
        Optional<User> userOpt = userDAO.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setAvatarPath(avatarPath);
            userDAO.update(user);
        }
    }
}
