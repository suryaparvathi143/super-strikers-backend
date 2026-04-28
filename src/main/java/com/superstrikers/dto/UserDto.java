package com.superstrikers.dto;

import com.superstrikers.entity.User;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String role;
    private String cricketRole;
    private String photoPath;
    private String phone;
    private String bio;
    private Integer jerseyNumber;
    private boolean active;
    private LocalDateTime createdAt;

    public static UserDto from(User u) {
        UserDto dto = new UserDto();
        dto.setId(u.getId());
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setRole(u.getRole().name());
        dto.setCricketRole(u.getCricketRole() != null ? u.getCricketRole().name() : null);
        dto.setPhotoPath(u.getPhotoPath());
        dto.setPhone(u.getPhone());
        dto.setBio(u.getBio());
        dto.setJerseyNumber(u.getJerseyNumber());
        dto.setActive(u.isActive());
        dto.setCreatedAt(u.getCreatedAt());
        return dto;
    }
}
