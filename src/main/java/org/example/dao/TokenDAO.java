package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.model.VerificationToken;

import java.sql.*;
import java.util.Optional;

public class TokenDAO {

    public void save(VerificationToken token) throws SQLException {
        String sql = "INSERT INTO verification_tokens (user_id, token, expiry_date, type) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, token.getUserId());
            stmt.setString(2, token.getToken());
            stmt.setTimestamp(3, token.getExpiryDate());
            stmt.setString(4, token.getType());

            stmt.executeUpdate();
        }
    }

    public Optional<VerificationToken> findByToken(String token) throws SQLException {
        String sql = "SELECT * FROM verification_tokens WHERE token = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, token);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new VerificationToken(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            rs.getString("token"),
                            rs.getTimestamp("expiry_date"),
                            rs.getString("type")));
                }
            }
        }
        return Optional.empty();
    }

    public void deleteByUserIdAndType(int userId, String type) throws SQLException {
        String sql = "DELETE FROM verification_tokens WHERE user_id = ? AND type = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setString(2, type);
            stmt.executeUpdate();
        }
    }
}
