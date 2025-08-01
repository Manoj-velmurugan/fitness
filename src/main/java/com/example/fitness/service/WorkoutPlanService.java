package com.example.fitness.service;

import com.example.fitness.dto.WorkoutExerciseRequest;
import com.example.fitness.dto.WorkoutPlanRequest;
import com.example.fitness.model.Trainer;
import com.example.fitness.model.WorkoutExercise;
import com.example.fitness.model.WorkoutPlan;
import com.example.fitness.repository.TrainerRepository;
import com.example.fitness.repository.WorkoutExerciseRepository;
import com.example.fitness.repository.WorkoutPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class WorkoutPlanService {

    @Autowired
    private TrainerRepository trainerRepository;

    @Autowired
    private WorkoutPlanRepository workoutPlanRepository;

    @Autowired
    private WorkoutExerciseRepository workoutExerciseRepository;

    // CREATE
    public String createWorkoutPlan(WorkoutPlanRequest request) {
        Trainer trainer = trainerRepository.findById(request.getTrainerId()).orElse(null);
        if (trainer == null) {
            return "Trainer with ID " + request.getTrainerId() + " not found.";
        }

        WorkoutPlan plan = new WorkoutPlan();
        plan.setTitle(request.getTitle());
        plan.setTrainer(trainer);
        plan.setTrainerName(trainer.getName());

        List<WorkoutExercise> exerciseList = new ArrayList<>();
        for (WorkoutExerciseRequest ex : request.getExercises()) {
            WorkoutExercise exercise = new WorkoutExercise();
            exercise.setExerciseName(ex.getExerciseName());
            exercise.setSets(ex.getSets());
            exercise.setReps(ex.getReps());
            exercise.setRestTime(ex.getRestTime());
            exercise.setWorkoutPlan(plan);
            exerciseList.add(exercise);
        }

        plan.setExercises(exerciseList);
        workoutPlanRepository.save(plan);

        return "Workout plan '" + plan.getTitle() + "' created successfully for trainer ID " + trainer.getId();
    }

    // UPDATE
    @Transactional
public String updatePlan(Long planId, WorkoutPlanRequest request) {
    WorkoutPlan existingPlan = workoutPlanRepository.findById(planId).orElse(null);
    if (existingPlan == null) {
        return "Workout plan not found.";
    }

    existingPlan.setTitle(request.getTitle());

    // Clear existing exercises (important for orphanRemoval=true to work properly)
    existingPlan.getExercises().clear();

    // Add new exercises
    List<WorkoutExercise> updatedExercises = new ArrayList<>();
    for (WorkoutExerciseRequest ex : request.getExercises()) {
        WorkoutExercise exercise = new WorkoutExercise();
        exercise.setExerciseName(ex.getExerciseName());
        exercise.setSets(ex.getSets());
        exercise.setReps(ex.getReps());
        exercise.setRestTime(ex.getRestTime());
        exercise.setWorkoutPlan(existingPlan);
        updatedExercises.add(exercise);
    }

    existingPlan.getExercises().addAll(updatedExercises);

    // Save changes
    workoutPlanRepository.save(existingPlan);

    return "Workout plan updated successfully.";
}

    // DELETE
    @Transactional
    public String deleteWorkoutPlan(Long planId) {
        WorkoutPlan plan = workoutPlanRepository.findById(planId).orElse(null);
        if (plan == null) {
            return "Workout Plan not found.";
        }

        workoutExerciseRepository.deleteAll(plan.getExercises());
        workoutPlanRepository.delete(plan);

        return "Workout Plan and its exercises deleted successfully.";
    }

    // GET ALL
    public List<WorkoutPlan> getAllPlans() {
        return workoutPlanRepository.findAll();
    }

    // GET BY ID
    public ResponseEntity<WorkoutPlan> getPlanById(Long planId) {
        WorkoutPlan plan = workoutPlanRepository.findById(planId).orElse(null);
        if (plan == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan);
    }
}
