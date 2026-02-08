package com.designpattern.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    public static final String ORDER_EVENT_TOPIC = "order_event";

    @Bean
    public NewTopic createOrderEventTopic() {
        return new NewTopic(ORDER_EVENT_TOPIC, 3, (short) 1);
    }
}

