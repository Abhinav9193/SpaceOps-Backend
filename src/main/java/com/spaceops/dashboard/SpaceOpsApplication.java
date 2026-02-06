package com.spaceops.dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpaceOpsApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpaceOpsApplication.class, args);
    }
}
