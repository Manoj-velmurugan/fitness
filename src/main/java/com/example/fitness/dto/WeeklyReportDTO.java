package com.example.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeeklyReportDTO {
    private Long userId;

    private int currentWeekCalories;
    private int lastWeekCalories;

    private int currentWeekDuration;
    private int lastWeekDuration;

    private int totalExercises;

    private double caloriesProgress;
    private double durationProgress;
}
