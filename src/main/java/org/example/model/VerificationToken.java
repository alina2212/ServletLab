package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerificationToken {
    private int id;
    private int userId;
    private String token;
    private Timestamp expiryDate;
    private String type; // EMAIL_VERIFICATION, PASSWORD_RESET

    public VerificationToken(int userId, String token, Timestamp expiryDate, String type) {
        this.userId = userId;
        this.token = token;
        this.expiryDate = expiryDate;
        this.type = type;
    }
}
