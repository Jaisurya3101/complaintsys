package com.example.ComplaintSystem.Controller;
import com.example.ComplaintSystem.Models.Complaint;
import com.example.ComplaintSystem.Models.User;
import com.example.ComplaintSystem.Service.ComplaintService;
import com.example.ComplaintSystem.dto.AllComplaints;
import com.example.ComplaintSystem.dto.ComplaintRequest;
import com.example.ComplaintSystem.dto.UpdateStatusRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ComplaintController {
    @Autowired
    ComplaintService service;

    @PostMapping("/complaintRegister")
    public String enterComplaint(@RequestBody ComplaintRequest request) {
        service.EnterComplaint(request);
        return "Complaint Registered successfully";
    }

    @GetMapping("/users/{userId}/complaints")
    public List<Complaint> retriveComplaints(@PathVariable("userId") Long userId) {
        return service.retriveComplaints(userId);
    }

    @GetMapping("/complaints")
    public List<AllComplaints> ListAllComplaint() {
        return service.ListAllComplaint();
    }

    @PutMapping("/complaints/{complaintId}/status")
    public String updateStatus(@PathVariable Long complaintId,
                               @RequestBody UpdateStatusRequest request) {

        service.updateStatus(complaintId, request);
        return "Status updated successfully";
    }
}
