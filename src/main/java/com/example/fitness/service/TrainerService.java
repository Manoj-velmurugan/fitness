package com.example.fitness.service;

import com.example.fitness.model.Trainer;
import com.example.fitness.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerService {

    @Autowired
    private TrainerRepository trainerRepository;

    public String createTrainer(Trainer trainer) {
        trainerRepository.save(trainer);
        return "Trainer '" + trainer.getName() + "' created successfully!";
    }

    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }
}
