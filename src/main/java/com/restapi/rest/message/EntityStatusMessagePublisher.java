package com.restapi.rest.message;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.restapi.rest.config.RabbitMQConfig;

@Service
public class EntityStatusMessagePublisher {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public EntityStatusMessagePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishStatusUpdate(EntityStatusUpdateMessage message) {
        System.out.println("Publishing message to exchange '" + RabbitMQConfig.ENTITY_EXCHANGE +
                "' with routing key '" + RabbitMQConfig.ENTITY_STATUS_ROUTING_KEY + "': " + message);
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ENTITY_EXCHANGE,
                RabbitMQConfig.ENTITY_STATUS_ROUTING_KEY,
                message
        );
    }
}