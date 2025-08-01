package com.example.fitness.service;

import com.example.fitness.dto.WorkoutLogRequest;
import com.example.fitness.model.User;
import com.example.fitness.model.WorkoutLog;
import com.example.fitness.repository.UserRepository;
import com.example.fitness.repository.WorkoutLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WorkoutLogService {

    @Autowired
    private WorkoutLogRepository workoutLogRepository;

    @Autowired
    private UserRepository userRepository;

    public String addWorkoutLog(WorkoutLogRequest request) {
        WorkoutLog log = new WorkoutLog();

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getUserId()));

        log.setUser(user);
        log.setExerciseName(request.getExerciseName());
        log.setWorkoutDate(LocalDate.parse(request.getWorkoutDate()));
        log.setDurationInMinutes(request.getDurationInMinutes());
        log.setCaloriesBurned(request.getCaloriesBurned());

        workoutLogRepository.save(log);
        return "Workout log saved successfully";
    }

    public String addWorkoutLogs(List<WorkoutLogRequest> requests) {
        for (WorkoutLogRequest request : requests) {
            WorkoutLog log = new WorkoutLog();

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getUserId()));

            log.setUser(user);
            log.setExerciseName(request.getExerciseName());
            log.setWorkoutDate(LocalDate.parse(request.getWorkoutDate()));
            log.setDurationInMinutes(request.getDurationInMinutes());
            log.setCaloriesBurned(request.getCaloriesBurned());

            workoutLogRepository.save(log);
        }
        return requests.size() + " logs saved successfully";
    }
}
