package com.designpattern.publisher;

import com.designpattern.entity.OrderEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEventKafkaPublisher {


    @Autowired
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public static final String ORDER_EVENT_TOPIC = "order_event";
    public void sendOrderEvent(OrderEvent orderEvent) {
        kafkaTemplate.send(ORDER_EVENT_TOPIC, orderEvent);
    }

}
