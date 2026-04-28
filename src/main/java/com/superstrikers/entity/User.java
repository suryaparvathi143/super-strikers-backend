package com.superstrikers.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private UserRole role = UserRole.PLAYER;

    @Enumerated(EnumType.STRING)
    @Column(name = "cricket_role")
    private CricketRole cricketRole;

    @Column(name = "photo_path")
    private String photoPath;

    private String phone;

    private String bio;

    @Column(name = "jersey_number")
    private Integer jerseyNumber;

    @Column(name = "is_active")
    @Builder.Default
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum UserRole {
        PLAYER, ADMIN
    }

    public enum CricketRole {
        BATSMAN, BOWLER, ALL_ROUNDER, WICKET_KEEPER
    }
}
