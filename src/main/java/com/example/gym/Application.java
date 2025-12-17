package com.example.gym;

import com.example.gym.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.UUID;

public class Application {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        GymFacade gymCrm = context.getBean(GymFacade.class);

        gymCrm.getTraining(UUID.fromString("f47ac10b-58cc-4372-a567-0e02b2c3d479"));
    }
}
