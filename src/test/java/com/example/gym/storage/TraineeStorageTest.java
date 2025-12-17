package com.example.gym.storage;


import com.example.gym.config.AppConfig;
import com.example.gym.entity.Trainee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringJUnitConfig(classes = AppConfig.class)
@TestPropertySource(properties = {"storage.trainee.file=classpath:trainees-test.csv"})
public class TraineeStorageTest {
    @Autowired
    private TraineeStorage traineeStorage;

    @Test
    void shouldLoadTraineesFromFileOnStartup() {
        Map<String, Trainee> trainees = traineeStorage.getTrainees();

        assertThat(trainees).hasSize(2);

        Trainee john = trainees.get("john.doe");
        assertThat(john).isNotNull();
        assertThat(john.getFirstName()).isEqualTo("John");
        assertThat(john.getLastName()).isEqualTo("Doe");
        assertThat(john.isActive()).isTrue();

        Trainee jane = trainees.get("jane.smith");
        assertThat(jane).isNotNull();
        assertThat(jane.isActive()).isFalse();
    }
}
