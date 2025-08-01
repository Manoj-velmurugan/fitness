package com.example.fitness.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class WorkoutLog {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String exerciseName;
    private int caloriesBurned;
    private int durationInMinutes; // optional if not needed


    private LocalDate workoutDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
