package com.restapi.rest.message;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.restapi.rest.config.RabbitMQConfig;
import com.restapi.rest.entities.EntityC;
import com.restapi.rest.repository.EntityRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Component
public class EntityStatusMessageConsumer {

    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final EntityRepository entityRepository;

    @Autowired
    public EntityStatusMessageConsumer(EntityRepository entityRepository) {
        this.entityRepository = entityRepository;
    }

    @RabbitListener(queues = RabbitMQConfig.ENTITY_STATUS_QUEUE)
    @Transactional
    public void receiveStatusUpdateMessage(EntityStatusUpdateMessage message) {
        System.out.println("--- Consumer received message at: " + LocalDateTime.now().format(dateTimeFormatter) +
                " for Mükellef ID: " + message.getEntityId() +
                ", new Status: " + message.getNewStatus() + " ---");

        Optional<EntityC> oEntity = entityRepository.findById(message.getEntityId());

        if (oEntity.isPresent()) {
            EntityC entity = oEntity.get();
            entity.setStatus(message.getNewStatus());
            entityRepository.save(entity);
            System.out.println(" Successfully updated mükellef " + entity.getId() + " status to " + entity.getStatus());
        }
        else {
            System.err.println(" Error: Mükellef with ID " + message.getEntityId() + " not found. Cannot update status.");
        }
    }
}
