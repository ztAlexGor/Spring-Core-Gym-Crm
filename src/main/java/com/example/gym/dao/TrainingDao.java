package com.example.gym.dao;

import com.example.gym.entity.Training;
import com.example.gym.storage.TrainingStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class TrainingDao {
    private TrainingStorage storage;

    @Autowired
    public void setStorage(TrainingStorage storage) {
        this.storage = storage;
    }

    public Training create(Training training) {
        return storage.getTrainings().put(training.getId(), training);
    }

    public Optional<Training> findByUuid(UUID uuid) {
        return Optional.ofNullable(storage.getTrainings().get(uuid));
    }
}
