package com.example.fitness.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private String email;
}
