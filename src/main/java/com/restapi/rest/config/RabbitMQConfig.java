package com.restapi.rest.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMQConfig {

    public static final String ENTITY_STATUS_QUEUE = "Entity_status_queue";

    public static final String ENTITY_EXCHANGE = "Entity_status_exchange";

    public static final String ENTITY_STATUS_ROUTING_KEY = "Entity_status_routing_key";

    @Bean
    public Queue EntityStatusQueue() {
        return new Queue(ENTITY_STATUS_QUEUE, true);
    }

    @Bean
    public DirectExchange EntityExchange() {
        return new DirectExchange(ENTITY_EXCHANGE);
    }

    @Bean
    public Binding binding(Queue entityStatusQueue, DirectExchange entityExchange) {
        return BindingBuilder.bind(entityStatusQueue).to(entityExchange).with(ENTITY_STATUS_ROUTING_KEY);
    }
}
