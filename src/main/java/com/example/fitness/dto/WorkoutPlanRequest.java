package com.example.fitness.dto;

import lombok.Data;

import java.util.List;

@Data
public class WorkoutPlanRequest {
    private String title;
    private Long trainerId;
    private List<WorkoutExerciseRequest> exercises;
}
