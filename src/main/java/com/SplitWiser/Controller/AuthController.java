package com.SplitWiser.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SplitWiser.Entity.AuthRequest;
import com.SplitWiser.Entity.AuthResponse;
import com.SplitWiser.Entity.Users;
import com.SplitWiser.Repository.UserRepository;
import com.SplitWiser.Service.Config.JwtUtil;



@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired AuthenticationManager authManager;
    @Autowired JwtUtil jwtUtil;
    @Autowired BCryptPasswordEncoder encoder;
    @Autowired UserRepository userRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
            String token = jwtUtil.generateToken(request.getEmail());
            return ResponseEntity.ok(new AuthResponse(token));

        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
    }

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
    	Users u = new Users();
        u.setPassword(encoder.encode(user.getPassword()));
        u.setName(user.getName());
        u.setRole(user.getRole());
     
       
        u.setEmail(user.getEmail());
        return userRepo.save(u);
    }
}
