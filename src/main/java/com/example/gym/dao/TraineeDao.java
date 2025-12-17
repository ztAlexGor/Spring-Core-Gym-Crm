package com.example.gym.dao;

import com.example.gym.entity.Trainee;
import com.example.gym.storage.TraineeStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Component
public class TraineeDao {
    private TraineeStorage storage;

    @Autowired
    public void setStorage(TraineeStorage storage) {
        this.storage = storage;
    }

    public void create(Trainee trainee) {
        storage.getTrainees().put(trainee.getUsername(), trainee);
    }

    public Trainee update(Trainee trainee) {
        return storage.getTrainees().put(trainee.getUsername(), trainee);
    }

    public Trainee delete(String username) {
        return storage.getTrainees().remove(username);
    }

    public Optional<Trainee> findByUsername(String username) {
        return Optional.ofNullable(storage.getTrainees().get(username));
    }

    public Set<String> getAllUsernames() {
        return storage.getTrainees().keySet();
    }
}
