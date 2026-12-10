package ru.arcanedice.backend.controller;

import org.springframework.web.bind.annotation.*;
import ru.arcanedice.backend.entity.Character;
import ru.arcanedice.backend.entity.User;
import ru.arcanedice.backend.repository.UserRepository;
import ru.arcanedice.backend.repository.CharacterRepository;
import ru.arcanedice.backend.security.JwtService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users/me/characters")
public class CharacterController {
    private final CharacterRepository characterRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public CharacterController(CharacterRepository characterRepository, UserRepository userRepository, JwtService jwtService) {
        this.characterRepository = characterRepository;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @GetMapping
    public List<Character> getMyCharacters(@RequestHeader("Authorization") String authHeader) {
        String userId = jwtService.extractUserId(authHeader.replace("Bearer ", ""));
        return characterRepository.findByUserId(userId);
    }

    @PostMapping
    public Character createCharacter(@RequestHeader("Authorization") String authHeader, @RequestBody Map<String, String> body) {
        String userId = jwtService.extractUserId(authHeader.replace("Bearer ", ""));
        User user = userRepository.findById(userId).orElseThrow();

        Character hero = new Character();
        hero.setName(body.get("name"));
        hero.setRace(body.get("race"));
        hero.setCharacterClass(body.get("characterClass")); // React отправляет именно это
        hero.setUser(user);

        return characterRepository.save(hero);
    }
}