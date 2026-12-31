package com.example.messaging_client;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "messaging.client")
public class MessagingClientProperties {
    private String url = "http://localhost:8081";
    private String serviceName;
}
