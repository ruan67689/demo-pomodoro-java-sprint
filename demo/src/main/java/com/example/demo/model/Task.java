package com.example.demo.model; // Ajuste para o seu pacote real

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private boolean completed;
    private int estimatedPomodoros;
    private int finishedPomodoros;
}