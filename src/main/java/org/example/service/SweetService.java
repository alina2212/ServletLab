package org.example.service;

import org.example.dao.AuditDAO;
import org.example.dao.SweetDAO;
import org.example.model.AuditLog;
import org.example.model.Sweet;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class SweetService {

    private final SweetDAO sweetDAO = new SweetDAO();
    private final AuditDAO auditDAO = new AuditDAO();

    public List<Sweet> getAllSweets() throws SQLException {
        return sweetDAO.findAll();
    }

    public List<Sweet> getSweets(int page, int size) throws SQLException {
        int offset = (page - 1) * size;
        return sweetDAO.findAll(size, offset);
    }

    public Optional<Sweet> getSweetById(int id) throws SQLException {
        return sweetDAO.findById(id);
    }

    public void createSweet(Sweet sweet, int userId) throws SQLException {
        Sweet saved = sweetDAO.save(sweet);
        auditDAO.save(new AuditLog(userId, "CREATE", "SWEET", saved.getId(), "Created sweet: " + saved.getName()));
    }

    public void updateSweet(Sweet sweet, int userId) throws SQLException {
        sweetDAO.update(sweet);
        auditDAO.save(new AuditLog(userId, "UPDATE", "SWEET", sweet.getId(), "Updated sweet: " + sweet.getName()));
    }

    public void deleteSweet(int id, int userId) throws SQLException {
        sweetDAO.delete(id);
        auditDAO.save(new AuditLog(userId, "DELETE", "SWEET", id, "Deleted sweet with ID: " + id));
    }
}
