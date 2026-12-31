package com.example.messaging_client;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(MessagingClientProperties.class)
public class MessagingClientAutoConfiguration {

    @Bean
    public MessagingClient messagingClient(MessagingClientProperties properties) {
        return new MessagingClient(properties);
    }
}
