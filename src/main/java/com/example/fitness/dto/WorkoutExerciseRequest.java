package com.example.fitness.dto;

import lombok.Data;

@Data
public class WorkoutExerciseRequest {
    private String exerciseName;
    private int sets;
    private int reps;
    private int restTime;
}
