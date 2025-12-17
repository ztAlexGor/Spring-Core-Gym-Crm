package com.example.gym.dao;

import com.example.gym.entity.Trainer;
import com.example.gym.storage.TrainerStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TrainerDaoTest {

    private TrainerDao trainerDao;
    private TrainerStorage storage;
    private Map<String, Trainer> trainerMap;

    @BeforeEach
    void setUp() {
        trainerMap = new HashMap<>();
        storage = mock(TrainerStorage.class);
        when(storage.getTrainers()).thenReturn(trainerMap);

        trainerDao = new TrainerDao();
        trainerDao.setStorage(storage);
    }

    @Test
    void create_shouldAddTrainerToStorage_whenValidTrainer() {
        Trainer trainer = new Trainer();
        trainer.setUsername("john");

        trainerDao.create(trainer);
        assertThat(trainerMap).containsEntry("john", trainer);
    }

    @Test
    void update_shouldReplaceTrainerInStorage_whenTrainerExists() {
        Trainer oldTrainer = new Trainer();
        oldTrainer.setUsername("john");
        trainerMap.put("john", oldTrainer);

        Trainer newTrainer = new Trainer();
        newTrainer.setUsername("john");

        Trainer returned = trainerDao.update(newTrainer);

        assertThat(trainerMap).containsEntry("john", newTrainer);
        assertThat(returned).isEqualTo(oldTrainer);
    }

    @Test
    void update_shouldAddTrainer_whenTrainerDoesNotExist() {
        Trainer trainer = new Trainer();
        trainer.setUsername("newTrainer");

        Trainer returned = trainerDao.update(trainer);

        assertThat(trainerMap).containsEntry("newTrainer", trainer);
        assertThat(returned).isNull(); // put returns null if there was no previous value
    }

    @Test
    void findByUsername_shouldReturnTrainer_whenTrainerExists() {
        Trainer trainer = new Trainer();
        trainer.setUsername("john");
        trainerMap.put("john", trainer);

        Optional<Trainer> result = trainerDao.findByUsername("john");
        assertThat(result).isPresent().contains(trainer);
    }

    @Test
    void findByUsername_shouldReturnEmpty_whenTrainerDoesNotExist() {
        Optional<Trainer> result = trainerDao.findByUsername("unknown");
        assertThat(result).isEmpty();
    }

    @Test
    void getAllUsernames_shouldReturnAllUsernames_whenTrainersExist() {
        trainerMap.put("john", new Trainer());
        trainerMap.put("mary", new Trainer());

        Set<String> usernames = trainerDao.getAllUsernames();
        assertThat(usernames).containsExactlyInAnyOrder("john", "mary");
    }

    @Test
    void getAllUsernames_shouldReturnEmptySet_whenNoTrainersExist() {
        Set<String> usernames = trainerDao.getAllUsernames();
        assertThat(usernames).isEmpty();
    }
}
