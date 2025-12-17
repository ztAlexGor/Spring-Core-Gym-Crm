package com.example.gym.storage;


import com.example.gym.entity.Trainee;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Getter
public class TraineeStorage {
    private final Map<String, Trainee> trainees = new ConcurrentHashMap<>();

    @Value("${storage.trainee.file}")
    private Resource initFile;

    @PostConstruct
    private void init() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(initFile.getInputStream()))) {
            reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTrainee)
                    .forEach(trainee -> trainees.put(trainee.getUsername(), trainee));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private Trainee parseTrainee(String line) {
        String[] tokens = line.split(",");

        Trainee trainee = new Trainee();
        trainee.setUsername(tokens[0]);
        trainee.setFirstName(tokens[1]);
        trainee.setLastName(tokens[2]);
        trainee.setDateOfBirth(LocalDate.parse(tokens[3]));
        trainee.setAddress(tokens[4]);
        trainee.setPassword(tokens[5]);
        trainee.setActive(Boolean.parseBoolean(tokens[6]));
        return trainee;
    }
}
