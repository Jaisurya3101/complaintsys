package com.example.ComplaintSystem.Controller;

import com.example.ComplaintSystem.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@ControllerAdvice
public class UserController {
    @Autowired
    UserService service;
    @PostMapping("/user/register")
    public String UserEntry(@RequestParam("username") String username,
                            @RequestParam("password") String password,
                            @RequestParam("email") String email,
                            @RequestParam("role") String role){
        if(service.UserEntry(username,password,email,role)){
            return "registered..";
        }else{
            return "Email is already present";
        }
    }
}
