package com.example.analyticsservice.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserRegisteredListener {

    @KafkaListener(topics = "user.registered", groupId = "analytics-group")
    public void handle(String message) {
        System.out.println("ANALYTICS SERVICE: received = " + message);
    }
}
