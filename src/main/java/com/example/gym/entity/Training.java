package com.example.gym.entity;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class Training {
    private UUID id;
    private String trainerUsername;
    private String traineeUsername;
    private String trainingName;
    private TrainingType trainingType;
    private LocalDate trainingDate;
    private int durationMinutes;
}

