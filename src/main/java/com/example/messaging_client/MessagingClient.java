package com.example.messaging_client;

import com.example.messaging_client.MessagingClientProperties;
import com.example.messaging_client.SendEmailClientRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.client.RestClient;

@Slf4j
public class MessagingClient {
    private final RestClient restClient;
    private final MessagingClientProperties properties;

    public MessagingClient(MessagingClientProperties properties) {
        this.properties = properties;
        this.restClient = RestClient.create(properties.getUrl());
    }

    public void sendEmail(SendEmailClientRequest request) {
        restClient.post()
                .uri("/emails")
                .header("X-Service-Name", properties.getServiceName())
                .body(request)
                .retrieve()
                .toBodilessEntity();
        log.info("Email request sent to {} with topic '{}'", request.address(), request.topic());
    }

    public boolean ping() {
        try {
            restClient.get()
                    .uri("/ping")
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (Exception e) {
            log.warn("Ping to MessagingService failed: {}", e.getMessage());
            return false;
        }
    }
}
