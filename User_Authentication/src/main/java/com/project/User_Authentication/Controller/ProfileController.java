package com.project.User_Authentication.Controller;


import com.project.User_Authentication.Entity.User;
import com.project.User_Authentication.Service.AuthService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final AuthService authService;

    public ProfileController(AuthService authService){
        this.authService=authService;
    }

    @GetMapping
    public User getProfile(Authentication authentication){
        return (User) authService.loadUserByUsername(authentication.getName());
    }
}
