package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {
    private int id;
    private int userId;
    private String action;
    private String entityName;
    private int entityId;
    private String details;
    private Timestamp timestamp;

    public AuditLog(int userId, String action, String entityName, int entityId, String details) {
        this.userId = userId;
        this.action = action;
        this.entityName = entityName;
        this.entityId = entityId;
        this.details = details;
    }
}
