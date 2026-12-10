package ru.arcanedice.backend.controller;

import org.springframework.web.bind.annotation.*;
import ru.arcanedice.backend.entity.User;
import ru.arcanedice.backend.repository.UserRepository;
import ru.arcanedice.backend.security.JwtService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public UserController(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @GetMapping("/me")
    public Map<String, Object> getMe(@RequestHeader("Authorization") String authHeader) {
        String userId = jwtService.extractUserId(authHeader.replace("Bearer ", ""));
        User user = userRepository.findById(userId).orElseThrow();

        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", user.getId());
        userMap.put("username", user.getUsername());
        userMap.put("email", user.getEmail());
        userMap.put("role", user.getRole());
        userMap.put("level", user.getLevel());
        userMap.put("xp", user.getXp());
        return userMap;
    }
}