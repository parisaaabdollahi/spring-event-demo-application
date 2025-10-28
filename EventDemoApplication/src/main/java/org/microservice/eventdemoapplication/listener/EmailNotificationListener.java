package org.microservice.eventdemoapplication.listener;

import org.microservice.eventdemoapplication.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {
    @Async
    @EventListener
    public void handleUserRegistration(UserRegisteredEvent event) {
        String threadName = Thread.currentThread().getName();
        System.out.println("\n--- 3. [ASYNC THREAD: " + threadName + "] Email Listener started.");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("--- 4. [ASYNC THREAD: " + threadName + "] Sending welcome email to: " + event.getEmail());
        System.out.println("--- 5. [ASYNC THREAD: " + threadName + "] Email Listener finished.");
    }

}
