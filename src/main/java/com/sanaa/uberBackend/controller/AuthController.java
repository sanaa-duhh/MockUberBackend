package com.sanaa.uberBackend.controller;

import com.sanaa.uberBackend.model.User;
import com.sanaa.uberBackend.service.UserService;
import com.sanaa.uberBackend.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager manager;
    private final UserService service;
    private final JwtUtil jwt;

    public AuthController(AuthenticationManager m, UserService s, JwtUtil j) {
        this.manager = m; this.service = s; this.jwt = j;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        // Do not return password in production; this returns the saved entity (including encoded password).
        return service.register(user.getUsername(), user.getPassword(), user.getRole());
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest req) {
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );
        UserDetails u = service.loadUserByUsername(req.getUsername());
        String role = u.getAuthorities().iterator().next().getAuthority();
        String token = jwt.generateToken(req.getUsername(), role);
        return Map.of("token", token);
    }

    public static class AuthRequest {
        private String username;
        private String password;

        public AuthRequest() {}

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
