package com.example.fitness.service;

import com.example.fitness.dto.WeeklyReportDTO;
import com.example.fitness.model.WorkoutLog;
import com.example.fitness.repository.WorkoutLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WeeklyReportService {

    @Autowired
    private WorkoutLogRepository workoutLogRepository;

    public WeeklyReportDTO generateWeeklyReport(Long userId) {
        LocalDate today = LocalDate.now();
        LocalDate currentWeekStart = today.minusDays(6);
        LocalDate lastWeekStart = today.minusDays(13);
        LocalDate lastWeekEnd = today.minusDays(7);

        // Get logs for both weeks
        List<WorkoutLog> currentWeekLogs = workoutLogRepository.findByUserIdAndWorkoutDateBetween(
                userId, currentWeekStart, today);
        List<WorkoutLog> lastWeekLogs = workoutLogRepository.findByUserIdAndWorkoutDateBetween(
                userId, lastWeekStart, lastWeekEnd);

        // Calculate totals
        int currentCalories = currentWeekLogs.stream().mapToInt(WorkoutLog::getCaloriesBurned).sum();
        int lastCalories = lastWeekLogs.stream().mapToInt(WorkoutLog::getCaloriesBurned).sum();

        int currentDuration = currentWeekLogs.stream()
                .mapToInt(WorkoutLog::getDurationInMinutes)
                .sum();

        int lastDuration = lastWeekLogs.stream()
                .mapToInt(WorkoutLog::getDurationInMinutes)
                .sum();

        int totalExercises = currentWeekLogs.size();

        // Calculate progress
        double calorieProgress = (lastCalories == 0) ? 100 : ((currentCalories - lastCalories) * 100.0 / lastCalories);
        double durationProgress = (lastDuration == 0) ? 100 : ((currentDuration - lastDuration) * 100.0 / lastDuration);

        return new WeeklyReportDTO(
                userId,
                currentCalories,
                lastCalories,
                currentDuration,
                lastDuration,
                totalExercises,
                Math.round(calorieProgress * 100.0) / 100.0,
                Math.round(durationProgress * 100.0) / 100.0);
    }
}
