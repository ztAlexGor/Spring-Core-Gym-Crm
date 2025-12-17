package com.example.gym.storage;

import com.example.gym.entity.Trainer;
import com.example.gym.entity.TrainingType;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Getter
public class TrainerStorage {
    private final Map<String, Trainer> trainers = new ConcurrentHashMap<>();

    @Value("${storage.trainer.file}")
    private Resource initFile;

    @PostConstruct
    private void init() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(initFile.getInputStream()))) {
            reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTrainer)
                    .forEach(trainer -> trainers.put(trainer.getUsername(), trainer));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private Trainer parseTrainer(String line) {
        String[] tokens = line.split(",");

        Trainer trainer = new Trainer();
        trainer.setUsername(tokens[0]);
        trainer.setFirstName(tokens[1]);
        trainer.setLastName(tokens[2]);
        trainer.setSpecialisation(TrainingType.valueOf(tokens[3]));
        trainer.setPassword(tokens[4]);
        trainer.setActive(Boolean.parseBoolean(tokens[5]));
        return trainer;
    }
}