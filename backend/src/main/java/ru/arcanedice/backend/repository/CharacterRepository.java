package ru.arcanedice.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.arcanedice.backend.entity.Character;
import java.util.List;

public interface CharacterRepository extends JpaRepository<Character, String> {
    List<Character> findByUserId(String userId);
}