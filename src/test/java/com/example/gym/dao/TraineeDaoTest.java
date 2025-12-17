package com.example.gym.dao;


import com.example.gym.entity.Trainee;
import com.example.gym.storage.TraineeStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TraineeDaoTest {

    private TraineeStorage storage;
    private TraineeDao traineeDao;
    private Map<String, Trainee> traineeMap;

    @BeforeEach
    public void setUp() {
        storage = mock(TraineeStorage.class);
        traineeMap = new ConcurrentHashMap<>();
        when(storage.getTrainees()).thenReturn(traineeMap);

        traineeDao = new TraineeDao();
        traineeDao.setStorage(storage);
    }

    @Test
    public void create_shouldStoreTraineeToStorageByUsername() {
        Trainee trainee = new Trainee();
        trainee.setUsername("john");

        traineeDao.create(trainee);

        assertThat(traineeMap).containsKey("john");
        assertThat(traineeMap.get("john")).isEqualTo(trainee);
    }

    @Test
    void update_shouldUpdateTrainee() {
        Trainee trainee = new Trainee();
        trainee.setUsername("jane");
        traineeMap.put("jane", new Trainee());

        Trainee oldTrainee = traineeDao.update(trainee);

        assertThat(oldTrainee).isNotNull();
        assertThat(trainee).isEqualTo(traineeMap.get("jane"));
    }

    @Test
    void delete_shouldDeleteTrainee_whenExists() {
        Trainee trainee = new Trainee();
        trainee.setUsername("mike");
        traineeMap.put("mike", trainee);

        Trainee deleted = traineeDao.delete("mike");

        assertThat(trainee).isEqualTo(deleted);
        assertThat(traineeMap).doesNotContainKey("mike");
    }

    @Test
    void delete_shouldDeleteTrainee_whenNotExists() {
        Trainee deleted = traineeDao.delete("mike");
        assertThat(deleted).isNull();
    }

    @Test
    void findByUsername_shouldReturnTraineeByUsername_whenExists() {
        Trainee trainee = new Trainee();
        trainee.setUsername("anna");
        traineeMap.put("anna", trainee);

        Optional<Trainee> found = traineeDao.findByUsername("anna");

        assertThat(found).isPresent();
        assertThat(found.get()).isEqualTo(trainee);
    }

    @Test
    void findByUsername_shouldReturnEmptyOptional_whenNotExists() {
        Trainee trainee = new Trainee();
        trainee.setUsername("anna");
        traineeMap.put("anna", trainee);

        Optional<Trainee> notFound = traineeDao.findByUsername("bob");
        assertThat(notFound).isEmpty();
    }

    @Test
    void getAllUsernames_shouldReturnSetWithAllUsernames() {
        traineeMap.put("user1", new Trainee());
        traineeMap.put("user2", new Trainee());

        Set<String> usernames = traineeDao.getAllUsernames();

        assertThat(usernames).size().isEqualTo(2);
        assertThat(usernames).contains("user1");
        assertThat(usernames).contains("user2");
    }
}
