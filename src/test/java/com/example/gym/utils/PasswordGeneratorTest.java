package com.example.gym.utils;

import com.example.gym.Utils.PasswordGenerator;
import com.example.gym.config.AppConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = AppConfig.class)
public class PasswordGeneratorTest {

    @Autowired
    private PasswordGenerator passwordGenerator;

    @Test
    public void generate_shouldGeneratePasswordOfLength10() {
        boolean isAllHasLength10 = Stream.generate(passwordGenerator::generate)
                .limit(10)
                .map(String::length)
                .allMatch(l -> l == 10);
        assertThat(isAllHasLength10).isTrue();
    }

    @Test
    public void generate_shouldGenerateRandomValues() {
        long uniquePasswordsNumber = Stream.generate(passwordGenerator::generate)
                .limit(1000)
                .distinct()
                .count();
        assertThat(uniquePasswordsNumber).isGreaterThan(800);
    }
}
