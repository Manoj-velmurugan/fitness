package com.example.fitness.controller;

import com.example.fitness.dto.TrainerRequest;
import com.example.fitness.model.Trainer;
import com.example.fitness.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trainer")
public class TrainerController {

    @Autowired
    private TrainerRepository trainerRepository;

    @PostMapping("/register")
    public String registerTrainer(@RequestBody TrainerRequest request) {
        Trainer trainer = new Trainer();
        trainer.setName(request.getName());
        trainer.setEmail(request.getEmail());
        trainerRepository.save(trainer);
        return "Trainer '" + trainer.getName() + "' registered successfully with ID " + trainer.getId();
    }

    @DeleteMapping("/{trainerId}")
    public String deleteTrainer(@PathVariable Long trainerId) {
    if (!trainerRepository.existsById(trainerId)) {
        return "Trainer with ID " + trainerId + " not found.";
    }
    trainerRepository.deleteById(trainerId);
    return "Trainer with ID " + trainerId + " deleted successfully.";
}

}
