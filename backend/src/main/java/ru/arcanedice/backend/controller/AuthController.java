package ru.arcanedice.backend.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import ru.arcanedice.backend.entity.User;
import ru.arcanedice.backend.repository.UserRepository;
import ru.arcanedice.backend.security.JwtService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, JwtService jwtService, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> body) {
        User user = new User();
        user.setUsername(body.get("username"));
        user.setEmail(body.get("email").toLowerCase());
        user.setPassword(passwordEncoder.encode(body.get("password")));
        user.setRole(body.getOrDefault("role", "player"));
        userRepository.save(user);
        return buildAuthResponse(user);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        User user = userRepository.findByEmail(body.get("email").toLowerCase())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(body.get("password"), user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }
        return buildAuthResponse(user);
    }

    private Map<String, Object> buildAuthResponse(User user) {
        String token = jwtService.generateToken(user);
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", user.getId());
        userMap.put("username", user.getUsername());
        userMap.put("email", user.getEmail());
        userMap.put("role", user.getRole());
        userMap.put("level", user.getLevel());
        userMap.put("xp", user.getXp());
        userMap.put("activeCharactersCount", 0);

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("user", userMap);
        return response;
    }
}