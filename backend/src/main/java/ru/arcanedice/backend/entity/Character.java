package ru.arcanedice.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "characters")
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    private String race;

    @Column(name = "character_class") // ВАЖНО: именно так ждет React
    private String characterClass;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}