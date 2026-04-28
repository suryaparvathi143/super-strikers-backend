package com.superstrikers.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String name;
    private String email;
    private String role;
    private String cricketRole;
    private String photoPath;

    public JwtResponse(String token, Long id, String name, String email,
                       String role, String cricketRole, String photoPath) {
        this.token = token;
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.cricketRole = cricketRole;
        this.photoPath = photoPath;
    }
}
