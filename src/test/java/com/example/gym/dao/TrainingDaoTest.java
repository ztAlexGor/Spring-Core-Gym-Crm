package com.example.gym.dao;

import com.example.gym.entity.Training;
import com.example.gym.storage.TrainingStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TrainingDaoTest {

    private TrainingDao trainingDao;
    private TrainingStorage storage;
    private Map<UUID, Training> trainingMap;

    @BeforeEach
    void setUp() {
        trainingMap = new HashMap<>();
        storage = mock(TrainingStorage.class);
        when(storage.getTrainings()).thenReturn(trainingMap);

        trainingDao = new TrainingDao();
        trainingDao.setStorage(storage);
    }

    @Test
    void create_shouldAddTrainingToStorage_whenValidTraining() {
        Training training = new Training();
        UUID id = UUID.randomUUID();
        training.setId(id);

        Training returned = trainingDao.create(training);

        assertThat(trainingMap).containsEntry(id, training);
        assertThat(returned).isNull();
    }

    @Test
    void findByUuid_shouldReturnTraining_whenTrainingExists() {
        Training training = new Training();
        UUID id = UUID.randomUUID();
        training.setId(id);
        trainingMap.put(id, training);

        Optional<Training> result = trainingDao.findByUuid(id);
        assertThat(result).isPresent().contains(training);
    }

    @Test
    void findByUuid_shouldReturnEmpty_whenTrainingDoesNotExist() {
        UUID id = UUID.randomUUID();
        Optional<Training> result = trainingDao.findByUuid(id);
        assertThat(result).isEmpty();
    }
}
