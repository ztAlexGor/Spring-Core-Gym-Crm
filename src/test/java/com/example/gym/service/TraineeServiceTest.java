package com.example.gym.service;

import com.example.gym.Utils.PasswordGenerator;
import com.example.gym.Utils.UsernameGenerator;
import com.example.gym.dao.TraineeDao;
import com.example.gym.entity.Trainee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TraineeServiceTest {
    private TraineeService traineeService;
    private TraineeDao traineeDao;
    private UsernameGenerator usernameGenerator;
    private PasswordGenerator passwordGenerator;

    @BeforeEach
    void setUp() {
        traineeDao = mock(TraineeDao.class);
        usernameGenerator = mock(UsernameGenerator.class);
        passwordGenerator = mock(PasswordGenerator.class);

        traineeService = new TraineeService(traineeDao, usernameGenerator, passwordGenerator);
    }

    @Test
    void create_shouldSetUsernameAndPasswordAndSave_whenValidTrainee() {
        Trainee trainee = new Trainee();
        trainee.setFirstName("John");
        trainee.setLastName("Doe");

        Set<String> existingUsernames = new HashSet<>();
        when(traineeDao.getAllUsernames()).thenReturn(existingUsernames);
        when(usernameGenerator.generate("John", "Doe", existingUsernames)).thenReturn("johndoe");
        when(passwordGenerator.generate()).thenReturn("password123");

        Trainee result = traineeService.create(trainee);

        // Check that username and password are set
        assertThat(result.getUsername()).isEqualTo("johndoe");
        assertThat(result.getPassword()).isEqualTo("password123");

        // Check that traineeDao.create was called with the trainee
        ArgumentCaptor<Trainee> captor = ArgumentCaptor.forClass(Trainee.class);
        verify(traineeDao).create(captor.capture());
        assertThat(captor.getValue()).isEqualTo(trainee);
    }

    @Test
    void update_shouldCallDaoUpdate_whenTraineeExists() {
        Trainee trainee = new Trainee();
        trainee.setUsername("johndoe");

        Trainee result = traineeService.update(trainee);

        verify(traineeDao).update(trainee);
        assertThat(result).isEqualTo(trainee);
    }

    @Test
    void delete_shouldCallDaoDelete_whenValidUsername() {
        String username = "johndoe";
        traineeService.delete(username);
        verify(traineeDao).delete(username);
    }

    @Test
    void select_shouldReturnTrainee_whenExists() {
        String username = "johndoe";
        Trainee trainee = new Trainee();
        trainee.setUsername(username);
        when(traineeDao.findByUsername(username)).thenReturn(Optional.of(trainee));

        Optional<Trainee> result = traineeService.select(username);

        assertThat(result).isPresent().contains(trainee);
    }

    @Test
    void select_shouldReturnEmpty_whenTraineeDoesNotExist() {
        String username = "unknown";
        when(traineeDao.findByUsername(username)).thenReturn(Optional.empty());

        Optional<Trainee> result = traineeService.select(username);

        assertThat(result).isEmpty();
    }
}
