package com.example.gym.service;

import com.example.gym.dao.TrainingDao;
import com.example.gym.entity.Training;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class TrainingService {
    private final TrainingDao trainingDao;

    public TrainingService(TrainingDao trainingDao) {
        this.trainingDao = trainingDao;
    }

    public Training create(Training training) {
        training.setId(UUID.randomUUID());
        var newTraining = trainingDao.create(training);
        log.info("Created Training for {} and {}", newTraining.getTrainerUsername(), newTraining.getTraineeUsername());
        return newTraining;
    }

    public Optional<Training> select(UUID uuid) {
        log.debug("Searching for training {}", uuid);
        return trainingDao.findByUuid(uuid);
    }
}
