package com.superstrikers.dto;

import com.superstrikers.entity.User;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank
    private String name;
    @Email @NotBlank
    private String email;
    @NotBlank @Size(min = 6)
    private String password;
    private User.CricketRole cricketRole;
    private String phone;
    private Integer jerseyNumber;
    private String bio;
}
