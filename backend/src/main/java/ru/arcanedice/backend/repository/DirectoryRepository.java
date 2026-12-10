package ru.arcanedice.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.arcanedice.backend.entity.DirectoryEntry;
import java.util.List;

public interface DirectoryRepository extends JpaRepository<DirectoryEntry, String> {
    List<DirectoryEntry> findByCategory(String category);
    List<DirectoryEntry> findTop3ByCategory(String category);
    List<DirectoryEntry> findByNameContainingIgnoreCase(String name); // Поиск по name
}