package com.example.gym.service;

import com.example.gym.dao.TrainingDao;
import com.example.gym.entity.Training;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TrainingServiceTest {

    private TrainingService trainingService;
    private TrainingDao trainingDao;

    @BeforeEach
    void setUp() {
        trainingDao = mock(TrainingDao.class);
        trainingService = new TrainingService(trainingDao);
    }

    @Test
    void create_shouldSetIdAndCallDao_whenValidTraining() {
        Training training = new Training();
        training.setTrainerUsername("trainer1");
        training.setTraineeUsername("trainee1");

        when(trainingDao.create(any(Training.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Training result = trainingService.create(training);

        assertThat(result.getId()).isNotNull();

        ArgumentCaptor<Training> captor = ArgumentCaptor.forClass(Training.class);
        verify(trainingDao).create(captor.capture());
        assertThat(captor.getValue()).isEqualTo(training);

        assertThat(result.getTrainerUsername()).isEqualTo("trainer1");
        assertThat(result.getTraineeUsername()).isEqualTo("trainee1");
    }

    @Test
    void select_shouldReturnTraining_whenTrainingExists() {
        UUID id = UUID.randomUUID();
        Training training = new Training();
        training.setId(id);

        when(trainingDao.findByUuid(id)).thenReturn(Optional.of(training));

        Optional<Training> result = trainingService.select(id);

        assertThat(result).isPresent().contains(training);
    }

    @Test
    void select_shouldReturnEmpty_whenTrainingDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(trainingDao.findByUuid(id)).thenReturn(Optional.empty());

        Optional<Training> result = trainingService.select(id);

        assertThat(result).isEmpty();
    }
}
