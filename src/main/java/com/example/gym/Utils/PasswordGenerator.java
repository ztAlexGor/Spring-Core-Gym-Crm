package com.example.gym.Utils;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PasswordGenerator {
    public String generate() {
        return UUID.randomUUID().toString()
                .replaceAll("-", "")
                .substring(0, 10);
    }
}
