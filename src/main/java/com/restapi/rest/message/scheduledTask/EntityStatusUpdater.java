package com.restapi.rest.message.scheduledTask;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.restapi.rest.entities.EntityC;
import com.restapi.rest.message.EntityStatusMessagePublisher;
import com.restapi.rest.message.EntityStatusUpdateMessage;
import com.restapi.rest.repository.EntityRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@Component
public class EntityStatusUpdater {

    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final EntityRepository entityRepository;
    private final EntityStatusMessagePublisher messagePublisher;
    private final Random random = new Random();

    private static final String STATUS_ACTIVE = "Active";
    private static final String STATUS_INACTIVE = "Inactive";

    @Autowired
    public EntityStatusUpdater(EntityRepository entityRepository, EntityStatusMessagePublisher messagePublisher) {
        this.entityRepository = entityRepository;
        this.messagePublisher = messagePublisher;
    }

    @Scheduled(fixedDelay = 30000)
    public void prepareRandomEntityStatusUpdates(){
        System.out.println("--- Starting random status update preparation at:" + LocalDateTime.now().format(dateTimeFormatter) + "---");

        List<EntityC> entityList = entityRepository.findAll();

        if (entityList.isEmpty()) {
            System.out.println("No entity found.");
            return;
        }

        System.out.println("Found " + entityList.size() + " entities.");
        int publishedCount = 0;

        for (EntityC entity : entityList) {
            boolean activate = random.nextBoolean();
            String newStatus = activate ? STATUS_ACTIVE : STATUS_INACTIVE;

            if(!entity.getStatus().equals(newStatus)){
                EntityStatusUpdateMessage message = new EntityStatusUpdateMessage(entity.getId(), newStatus, entity.getStatus());
                messagePublisher.publishStatusUpdate(message);
                publishedCount++;
            }
        }
        System.out.println("--- Finished random status update preparation. Total messages published: " + publishedCount +
                " at: " + LocalDateTime.now().format(dateTimeFormatter) + " ---");
    }
}
