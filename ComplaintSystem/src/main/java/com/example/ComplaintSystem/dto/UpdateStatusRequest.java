package com.example.ComplaintSystem.dto;

import com.example.ComplaintSystem.Models.Status;
import lombok.Data;

@Data
public class UpdateStatusRequest {

    private Status status;

}