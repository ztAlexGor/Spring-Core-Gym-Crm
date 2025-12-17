package com.example.gym.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Trainer extends User {
    private TrainingType specialisation;

    public Trainer(String firstName, String lastName, TrainingType specialisation) {
        super(firstName, lastName);
        this.specialisation = specialisation;
    }
}
