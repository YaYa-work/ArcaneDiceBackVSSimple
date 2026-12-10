package ru.arcanedice.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "directory")
public class DirectoryEntry {
    @Id
    private String id;

    @Column(nullable = false)
    private String category; // RACE, CLASS

    @Column(nullable = false)
    private String name; // ВАЖНО: React ждет name (а не title)

    private String type;

    @Column(columnDefinition = "TEXT")
    private String shortDescription;

    @Column(columnDefinition = "TEXT")
    private String fullText;
}