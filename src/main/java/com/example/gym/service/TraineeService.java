package com.example.gym.service;

import com.example.gym.dao.TraineeDao;
import com.example.gym.Utils.PasswordGenerator;
import com.example.gym.Utils.UsernameGenerator;
import com.example.gym.entity.Trainee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class TraineeService {
    private final TraineeDao traineeDao;
    private final UsernameGenerator usernameGenerator;
    private final PasswordGenerator passwordGenerator;

    public TraineeService(TraineeDao traineeDao, UsernameGenerator usernameGenerator, PasswordGenerator passwordGenerator) {
        this.traineeDao = traineeDao;
        this.usernameGenerator = usernameGenerator;
        this.passwordGenerator = passwordGenerator;
    }

    public Trainee create(Trainee trainee) {
        String username = usernameGenerator.generate(trainee.getFirstName(),
                trainee.getLastName(),
                traineeDao.getAllUsernames());
        trainee.setUsername(username);
        trainee.setPassword(passwordGenerator.generate());

        traineeDao.create(trainee);
        log.info("Created trainee {}", username);
        return trainee;
    }

    public Trainee update(Trainee trainee) {
        traineeDao.update(trainee);
        log.info("Updated trainee {}", trainee.getUsername());
        return trainee;
    }

    public void delete(String username) {
        traineeDao.delete(username);
        log.info("Deleted trainee {}", username);
    }

    public Optional<Trainee> select(String username) {
        log.debug("Searching for trainee {}", username);
        return traineeDao.findByUsername(username);
    }
}
