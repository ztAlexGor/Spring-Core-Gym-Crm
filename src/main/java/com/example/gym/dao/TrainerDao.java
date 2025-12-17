package com.example.gym.dao;

import com.example.gym.entity.Trainer;
import com.example.gym.storage.TrainerStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Component
public class TrainerDao {
    private TrainerStorage storage;

    @Autowired
    public void setStorage(TrainerStorage storage) {
        this.storage = storage;
    }

    public void create(Trainer trainer) {
        storage.getTrainers().put(trainer.getUsername(), trainer);
    }

    public Trainer update(Trainer trainer) {
        return storage.getTrainers().put(trainer.getUsername(), trainer);
    }

    public Optional<Trainer> findByUsername(String username) {
        return Optional.ofNullable(storage.getTrainers().get(username));
    }

    public Set<String> getAllUsernames() {
        return storage.getTrainers().keySet();
    }
}
