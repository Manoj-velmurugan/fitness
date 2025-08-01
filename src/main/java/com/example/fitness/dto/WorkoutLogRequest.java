package com.example.fitness.dto;

import lombok.Data;

@Data
public class WorkoutLogRequest {
    private Long userId;
    private String exerciseName;
    private int caloriesBurned;
    private int durationInMinutes;
    private String workoutDate;  // in YYYY-MM-DD format
}
