package com.example.fitness.controller;

import com.example.fitness.dto.WorkoutLogRequest;
import com.example.fitness.service.WorkoutLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class WorkoutLogController {

    @Autowired
    private WorkoutLogService workoutLogService;

    @PostMapping("/add")
    public String addWorkoutLogs(@RequestBody List<WorkoutLogRequest> requests) {
        return workoutLogService.addWorkoutLogs(requests);
    }
}
