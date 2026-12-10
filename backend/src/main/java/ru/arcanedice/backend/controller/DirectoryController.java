package ru.arcanedice.backend.controller;

import org.springframework.web.bind.annotation.*;
import ru.arcanedice.backend.entity.DirectoryEntry;
import ru.arcanedice.backend.repository.DirectoryRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/directory")
public class DirectoryController {
    private final DirectoryRepository repo;

    public DirectoryController(DirectoryRepository repo) { this.repo = repo; }

    @GetMapping("/featured")
    public Map<String, List<DirectoryEntry>> getFeatured() {
        return Map.of(
                "featuredRaces", repo.findTop3ByCategory("RACE"),
                "featuredClasses", repo.findTop3ByCategory("CLASS")
        );
    }

    @GetMapping("/{category}")
    public List<DirectoryEntry> getByCategory(@PathVariable String category) {
        String cat = switch (category) {
            case "races" -> "RACE";
            case "classes" -> "CLASS";
            case "spells" -> "SPELL";
            default -> "RULE";
        };
        return repo.findByCategory(cat);
    }

    @GetMapping("/{category}/{id}")
    public DirectoryEntry getById(@PathVariable String category, @PathVariable String id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    @GetMapping("/search")
    public List<DirectoryEntry> search(@RequestParam String q) {
        return repo.findByNameContainingIgnoreCase(q);
    }
}