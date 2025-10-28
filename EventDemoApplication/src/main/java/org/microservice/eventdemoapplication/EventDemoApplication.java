package org.microservice.eventdemoapplication;

import org.microservice.eventdemoapplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventDemoApplication implements CommandLineRunner {
    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(EventDemoApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        long startTime = System.currentTimeMillis();
        System.out.println("Application started. Registering user...");
        userService.registerUser("parisa_cp","p.abd@gmail.com");

        long endTime = System.currentTimeMillis();

        System.out.println("\n--- 6. [MAIN THREAD] Total elapsed time in main flow: " + endTime + "ms");
        System.out.println("Main thread finished execution. Waiting for async tasks to complete...");
    }
}
