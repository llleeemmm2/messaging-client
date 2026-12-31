package com.example.messaging_client;

public record SendEmailClientRequest(
        String address,
        String topic,
        String body
) {
}
