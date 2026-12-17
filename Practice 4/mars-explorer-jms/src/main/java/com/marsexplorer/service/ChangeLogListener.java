package com.marsexplorer.service;

import com.marsexplorer.model.ChangeEvent;
import com.marsexplorer.model.ChangeLog;
import com.marsexplorer.repository.ChangeLogRepository;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.Set;

@Component
public class ChangeLogListener {

    private static final Set<String> EVENT_TYPES =
            Set.of("INSERT", "UPDATE", "DELETE");

    private static final Set<String> ENTITY_TYPES =
            Set.of("Rover", "Mission", "Research");

    private final ChangeLogRepository changeLogRepository;
    private final ObjectMapper objectMapper;

    public ChangeLogListener(ChangeLogRepository changeLogRepository,
                             ObjectMapper objectMapper) {
        this.changeLogRepository = changeLogRepository;
        this.objectMapper = objectMapper;
    }

    @JmsListener(destination = "mars.changes")
    public void receiveMessage(String message) {
        try {
            ChangeEvent event =
                    objectMapper.readValue(message, ChangeEvent.class);

            validateEvent(event);

            ChangeLog log = new ChangeLog(
                    event.getEventType(),
                    event.getEntityType(),
                    event.getEntityId(),
                    event.getDetails(),
                    event.getTimestamp()
            );

            changeLogRepository.save(log);

            System.out.println(
                    "Change log saved: "
                    + event.getEntityType()
                    + " #" + event.getEntityId()
            );

        } catch (Exception e) {
            System.err.println(
                    "Invalid JMS message: " + e.getMessage()
            );
            throw new IllegalArgumentException(
                    "Не удалось обработать JMS-сообщение", e
            );
        }
    }

    private void validateEvent(ChangeEvent event) {
        if (event == null
                || !EVENT_TYPES.contains(event.getEventType())
                || !ENTITY_TYPES.contains(event.getEntityType())
                || event.getEntityId() == null
                || event.getEntityId() <= 0
                || event.getDetails() == null
                || event.getTimestamp() == null) {
            throw new IllegalArgumentException(
                    "Некорректная структура события"
            );
        }
    }
}
