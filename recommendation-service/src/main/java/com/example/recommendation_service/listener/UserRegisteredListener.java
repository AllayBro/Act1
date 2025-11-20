package com.example.recommendation_service.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserRegisteredListener {

    @KafkaListener(topics = "user.registered", groupId = "recommendation-group")
    public void handle(String message) {
        System.out.println("RECOMMENDATION SERVICE: received = " + message);
    }
}
