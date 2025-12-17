package com.example.gym.storage;

import com.example.gym.entity.Training;
import com.example.gym.entity.TrainingType;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@Component
@Getter
public class TrainingStorage {
    private final Map<UUID, Training> trainings = new ConcurrentHashMap<>();

    @Value("${storage.training.file}")
    private Resource initFile;

    @PostConstruct
    private void init() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(initFile.getInputStream()))) {
            reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTraining)
                    .forEach(training -> trainings.put(training.getId(), training));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private Training parseTraining(String line) {
        String[] tokens = line.split(",");

        Training training = new Training();
        training.setId(UUID.fromString(tokens[0]));
        training.setTrainerUsername(tokens[1]);
        training.setTraineeUsername(tokens[2]);
        training.setTrainingName(tokens[3]);
        training.setTrainingType(TrainingType.valueOf(tokens[4]));
        training.setTrainingDate(LocalDate.parse(tokens[5]));
        training.setDurationMinutes(Integer.parseInt(tokens[6]));
        return training;
    }
}
