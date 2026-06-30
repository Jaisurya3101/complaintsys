package com.example.ComplaintSystem.dto;

import com.example.ComplaintSystem.Models.Status;
import com.example.ComplaintSystem.Models.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AllComplaints {
    private Long complaintId;
    private String title;
    private String description;
    private Status status;;
    private LocalDateTime createdAt;
    private Long userId;
}
