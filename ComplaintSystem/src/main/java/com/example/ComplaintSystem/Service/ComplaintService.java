package com.example.ComplaintSystem.Service;
import java.time.LocalDateTime;
import java.util.List;

import com.example.ComplaintSystem.Models.Complaint;
import com.example.ComplaintSystem.Models.Status;
import com.example.ComplaintSystem.Models.User;
import com.example.ComplaintSystem.Repository.ComplaintRepo;
import com.example.ComplaintSystem.Repository.UserRepo;
import com.example.ComplaintSystem.dto.AllComplaints;
import com.example.ComplaintSystem.dto.ComplaintRequest;
import com.example.ComplaintSystem.dto.UpdateStatusRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ComplaintService {
    @Autowired
    ComplaintRepo repo;
    @Autowired
    UserRepo repo1;
    public void EnterComplaint(ComplaintRequest request) {
        User user = repo1.findById(request.getUserId()).orElseThrow(()-> new RuntimeException("user not found"));
        Complaint complaint = new Complaint(request.getTitle() , request.getDescription() , Status.PENDING , LocalDateTime.now(), user);
        repo.save(complaint);
    }
        public List<Complaint> retriveComplaints(Long userId) {
            User user = repo1.findById(userId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
            return repo.findByUser(user);
    }

    public List<AllComplaints> ListAllComplaint() {
        List<Complaint> complaints = repo.findAll();

        return complaints.stream()
                .map(c -> {
                    AllComplaints dto = new AllComplaints();
                    dto.setComplaintId(c.getComplaintId());
                    dto.setTitle(c.getTitle());
                    dto.setDescription(c.getDescription());
                    dto.setStatus(c.getStatus());
                    dto.setCreatedAt(c.getCreatedAt());
                    dto.setUserId(c.getUser().getUserId());
                    return dto;
                })
                .toList();
    }

    public void updateStatus(Long complaintId, UpdateStatusRequest request) {

        Complaint complaint = repo.findById(complaintId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));

        Status currentStatus = complaint.getStatus();
        Status newStatus = request.getStatus();

        if (currentStatus == Status.PENDING && newStatus == Status.IN_PROGRESS) {
        }
        else if (currentStatus == Status.IN_PROGRESS && newStatus == Status.RESOLVED) {
        }
        else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid status transition"
            );
        }

        complaint.setStatus(newStatus);
        repo.save(complaint);
    }
}
