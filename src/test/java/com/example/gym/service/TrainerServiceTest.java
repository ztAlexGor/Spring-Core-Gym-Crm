package com.example.gym.service;

import com.example.gym.Utils.PasswordGenerator;
import com.example.gym.Utils.UsernameGenerator;
import com.example.gym.dao.TrainerDao;
import com.example.gym.entity.Trainer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TrainerServiceTest {

    private TrainerService trainerService;
    private TrainerDao trainerDao;
    private UsernameGenerator usernameGenerator;
    private PasswordGenerator passwordGenerator;

    @BeforeEach
    void setUp() {
        trainerDao = mock(TrainerDao.class);
        usernameGenerator = mock(UsernameGenerator.class);
        passwordGenerator = mock(PasswordGenerator.class);

        trainerService = new TrainerService(trainerDao, usernameGenerator, passwordGenerator);
    }

    @Test
    void create_shouldSetUsernameAndPasswordAndSave_whenValidTrainer() {
        Trainer trainer = new Trainer();
        trainer.setFirstName("Alice");
        trainer.setLastName("Smith");

        Set<String> existingUsernames = new HashSet<>();
        when(trainerDao.getAllUsernames()).thenReturn(existingUsernames);
        when(usernameGenerator.generate("Alice", "Smith", existingUsernames)).thenReturn("alicesmith");
        when(passwordGenerator.generate()).thenReturn("securePass123");

        Trainer result = trainerService.create(trainer);

        // Check that username and password are set
        assertThat(result.getUsername()).isEqualTo("alicesmith");
        assertThat(result.getPassword()).isEqualTo("securePass123");

        // Verify that trainerDao.create was called with the trainer
        ArgumentCaptor<Trainer> captor = ArgumentCaptor.forClass(Trainer.class);
        verify(trainerDao).create(captor.capture());
        assertThat(captor.getValue()).isEqualTo(trainer);
    }

    @Test
    void update_shouldCallDaoUpdate_whenTrainerExists() {
        Trainer trainer = new Trainer();
        trainer.setUsername("alicesmith");

        Trainer result = trainerService.update(trainer);

        verify(trainerDao).update(trainer);
        assertThat(result).isEqualTo(trainer);
    }

    @Test
    void select_shouldReturnTrainer_whenTrainerExists() {
        String username = "alicesmith";
        Trainer trainer = new Trainer();
        trainer.setUsername(username);
        when(trainerDao.findByUsername(username)).thenReturn(Optional.of(trainer));

        Optional<Trainer> result = trainerService.select(username);

        assertThat(result).isPresent().contains(trainer);
    }

    @Test
    void select_shouldReturnEmpty_whenTrainerDoesNotExist() {
        String username = "unknown";
        when(trainerDao.findByUsername(username)).thenReturn(Optional.empty());

        Optional<Trainer> result = trainerService.select(username);

        assertThat(result).isEmpty();
    }
}
