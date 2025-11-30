package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.model.AuditLog;

import java.sql.*;

public class AuditDAO {

    public void save(AuditLog log) throws SQLException {
        String sql = "INSERT INTO audit_logs (user_id, action, entity_name, entity_id, details, timestamp) VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, log.getUserId());
            stmt.setString(2, log.getAction());
            stmt.setString(3, log.getEntityName());
            stmt.setInt(4, log.getEntityId());
            stmt.setString(5, log.getDetails());

            stmt.executeUpdate();
        }
    }
}
