package com.example.ComplaintSystem.Repository;

import com.example.ComplaintSystem.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User,Long>  {
    boolean existsByEmail(String email);

    List<User> findByuserId(User attr0);
}
