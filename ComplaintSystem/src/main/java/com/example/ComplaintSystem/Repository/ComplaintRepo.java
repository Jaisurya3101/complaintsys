package com.example.ComplaintSystem.Repository;

import com.example.ComplaintSystem.Models.Complaint;
import com.example.ComplaintSystem.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepo extends JpaRepository<Complaint,Long> {
    List<Complaint> findByUser(User userId);
}
