package com.example.gym.service;

import com.example.gym.Utils.PasswordGenerator;
import com.example.gym.Utils.UsernameGenerator;
import com.example.gym.dao.TrainerDao;
import com.example.gym.entity.Trainer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class TrainerService {
    private final TrainerDao trainerDao;
    private final UsernameGenerator usernameGenerator;
    private final PasswordGenerator passwordGenerator;

    public TrainerService(TrainerDao trainerDao, UsernameGenerator usernameGenerator, PasswordGenerator passwordGenerator) {
        this.trainerDao = trainerDao;
        this.usernameGenerator = usernameGenerator;
        this.passwordGenerator = passwordGenerator;
    }

    public Trainer create(Trainer Trainer) {
        String username = usernameGenerator.generate(Trainer.getFirstName(),
                Trainer.getLastName(),
                trainerDao.getAllUsernames());
        Trainer.setUsername(username);
        Trainer.setPassword(passwordGenerator.generate());

        trainerDao.create(Trainer);
        log.info("Created Trainer {}", username);
        return Trainer;
    }

    public Trainer update(Trainer Trainer) {
        trainerDao.update(Trainer);
        log.info("Updated Trainer {}", Trainer.getUsername());
        return Trainer;
    }

    public Optional<Trainer> select(String username) {
        log.debug("Searching for trainer {}", username);
        return trainerDao.findByUsername(username);
    }
}
