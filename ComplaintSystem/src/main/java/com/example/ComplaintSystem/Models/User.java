package com.example.ComplaintSystem.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String username;
    private String password;
    @Column(unique = true , nullable = false)
    private String email;
    private String role;

    public User(String username, String password, String email, String role) {
        this.username=username;
        this.email=email;
        this.password=password;
        this.role=role;
    }

    public User() {

    }
}
