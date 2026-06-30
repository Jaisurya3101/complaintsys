package com.example.ComplaintSystem.Service;
import com.example.ComplaintSystem.Models.User;
import com.example.ComplaintSystem.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepo repo;
    public boolean UserEntry(String username, String password, String email, String role) {
        if (repo.existsByEmail(email)) {
            return false;
        }
        else {
            User user = new User(username, password, email, role);
            repo.save(user);
        }
        return true ;
    }
}
