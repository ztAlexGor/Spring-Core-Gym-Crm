package com.example.gym.utils;

import com.example.gym.Utils.UsernameGenerator;
import com.example.gym.config.AppConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = AppConfig.class)
public class UsernameGeneratorTest {
    @Autowired
    private UsernameGenerator usernameGenerator;

    @Test
    void generate_shouldReturnBaseUsername_whenNotExisting() {
        Set<String> existing = new HashSet<>();
        String result = usernameGenerator.generate("john", "doe", existing);
        assertThat(result).isEqualTo("john.doe");
    }

    @Test
    void generate_shouldAppendOne_whenBaseUsernameExists() {
        Set<String> existing = Set.of("john.doe");
        String result = usernameGenerator.generate("john", "doe", existing);
        assertThat(result).isEqualTo("john.doe1");
    }

    @Test
    void generate_shouldIncrementCounterUntilFreeUsernameFound() {
        Set<String> existing = Set.of(
                "john.doe",
                "john.doe1",
                "john.doe2"
        );
        String result = usernameGenerator.generate("john", "doe", existing);
        assertThat(result).isEqualTo("john.doe3");
    }

    @Test
    void generate_shouldWorkWithLargeExistingSet() {
        Set<String> existing = IntStream.range(1, 100)
                .mapToObj(i -> "john.doe" + i)
                .collect(Collectors.toSet());
        existing.add("john.doe");

        String result = usernameGenerator.generate("john", "doe", existing);

        assertThat(result).isEqualTo("john.doe100");
    }

    @Test
    void generate_shouldNotModifyExistingSet() {
        Set<String> existing = new HashSet<>();
        existing.add("john.doe");

        Set<String> copyBefore = new HashSet<>(existing);

        usernameGenerator.generate("john", "doe", existing);

        assertThat(copyBefore).isEqualTo(existing);
    }
}
