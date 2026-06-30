package com.example.ComplaintSystem.Models;
//import com.example.ComplaintSystem.Models.User;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long complaintId;
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private Status status;
    private LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Complaint(String title, String description, Status status, LocalDateTime createdAt, User user) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.user = user;
    }

    public Complaint() {

    }
}
