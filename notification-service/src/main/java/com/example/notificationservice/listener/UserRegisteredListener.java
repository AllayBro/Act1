package com.example.notificationservice.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserRegisteredListener {

    @KafkaListener(topics = "user.registered", groupId = "notification-group")
    public void handleUserRegistered(String message) {
        System.out.println("NOTIFICATION SERVICE: received event = " + message);
    }
}
