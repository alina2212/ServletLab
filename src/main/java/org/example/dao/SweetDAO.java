package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.model.Sweet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SweetDAO {

    public Sweet save(Sweet sweet) throws SQLException {
        String sql = "INSERT INTO sweets (name, description, price) VALUES (?, ?, ?) RETURNING id";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sweet.getName());
            stmt.setString(2, sweet.getDescription());
            stmt.setBigDecimal(3, sweet.getPrice());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    sweet.setId(rs.getInt("id"));
                    return sweet;
                }
            }
        }
        throw new SQLException("Failed to save sweet");
    }

    public List<Sweet> findAll() throws SQLException {
        List<Sweet> sweets = new ArrayList<>();
        String sql = "SELECT * FROM sweets ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sweets.add(mapResultSetToSweet(rs));
            }
        }
        return sweets;
    }

    public List<Sweet> findAll(int limit, int offset) throws SQLException {
        List<Sweet> sweets = new ArrayList<>();
        String sql = "SELECT * FROM sweets ORDER BY id LIMIT ? OFFSET ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, limit);
            stmt.setInt(2, offset);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    sweets.add(mapResultSetToSweet(rs));
                }
            }
        }
        return sweets;
    }

    public Optional<Sweet> findById(int id) throws SQLException {
        String sql = "SELECT * FROM sweets WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToSweet(rs));
                }
            }
        }
        return Optional.empty();
    }

    public void update(Sweet sweet) throws SQLException {
        String sql = "UPDATE sweets SET name = ?, description = ?, price = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sweet.getName());
            stmt.setString(2, sweet.getDescription());
            stmt.setBigDecimal(3, sweet.getPrice());
            stmt.setInt(4, sweet.getId());

            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM sweets WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Sweet mapResultSetToSweet(ResultSet rs) throws SQLException {
        return new Sweet(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getBigDecimal("price"));
    }
}
