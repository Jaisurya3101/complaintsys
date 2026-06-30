package com.example.ComplaintSystem.dto;

import lombok.Data;
@Data
public class ComplaintRequest {
        private String title;
        private String description;
        private Long userId;

}
