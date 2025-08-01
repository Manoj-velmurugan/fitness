package com.example.fitness.controller;

import com.example.fitness.dto.WorkoutPlanRequest;
import com.example.fitness.model.WorkoutPlan;
import com.example.fitness.service.WorkoutPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class WorkoutPlanController {

    @Autowired
    private WorkoutPlanService workoutPlanService;

    @PostMapping("/create")
    public String createPlan(@RequestBody WorkoutPlanRequest request) {
        return workoutPlanService.createWorkoutPlan(request);
    }

    @DeleteMapping("/{planId}")
    public String deletePlan(@PathVariable Long planId) {
        return workoutPlanService.deleteWorkoutPlan(planId);
    }

    @PutMapping("/{planId}")
    public String updatePlan(@PathVariable Long planId, @RequestBody WorkoutPlanRequest request) {
        return workoutPlanService.updatePlan(planId, request);
    }

    @GetMapping("/all")
    public List<WorkoutPlan> getAllPlans() {
        return workoutPlanService.getAllPlans();
    }
    
    @GetMapping("/{planId}")
    public ResponseEntity<WorkoutPlan> getPlanById(@PathVariable Long planId) {
        return workoutPlanService.getPlanById(planId);
    }
}
