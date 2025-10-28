package org.microservice.eventdemoapplication.event;

public class UserRegisteredEvent {
    private String username;
    private String email;

    public UserRegisteredEvent(String username, String email) {
        this.username = username;
        this.email = email;
    }

    @Override
    public String toString() {
        return "UserRegisteredEvent [username=" + username + "]";
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
