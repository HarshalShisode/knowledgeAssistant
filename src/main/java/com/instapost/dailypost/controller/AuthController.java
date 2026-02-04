package com.instapost.dailypost.controller;

import com.instapost.dailypost.config.JwtUtil;
import com.instapost.dailypost.model.User;
import com.instapost.dailypost.service.UserService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    AuthController(UserService userService,JwtUtil jwtUtil){
        this.userService=userService;
        this.jwtUtil=jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user){
        userService.saveUser(user);
        return "user saved successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        if(userService.validateUser(user.getUsername(),user.getPassword())){
            return jwtUtil.generateToken(user.getUsername(),"ROLE_USER");
        }
        throw new RuntimeException("Invalid credentials");
    }

    @GetMapping("/oauth2/callback/google")
    public String googleCallback(OAuth2AuthenticationToken authentication) {
        String email = authentication.getPrincipal().getAttribute("email");
        // Optionally map Google user to local DB record
        return jwtUtil.generateToken(email, "ROLE_USER");
    }
}
