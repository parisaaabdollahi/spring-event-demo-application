package org.microservice.eventdemoapplication.service;

import org.microservice.eventdemoapplication.event.UserRegisteredEvent;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final ApplicationEventPublisher eventPublisher;


    public UserService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }



    public void registerUser(String username, String email) {
        System.out.println("1- user registering for "+ username+" is started");

        try{
         Thread.sleep(500);
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }

        UserRegisteredEvent event = new UserRegisteredEvent(username, email);
        eventPublisher.publishEvent(event);

        System.out.println("--- 2. [MAIN THREAD] Event published. User registration finished.");
    }
}
