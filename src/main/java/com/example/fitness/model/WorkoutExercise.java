package com.example.fitness.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class WorkoutExercise {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String exerciseName;
    private int sets;
    private int reps;
    private int restTime;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private WorkoutPlan workoutPlan;
}
