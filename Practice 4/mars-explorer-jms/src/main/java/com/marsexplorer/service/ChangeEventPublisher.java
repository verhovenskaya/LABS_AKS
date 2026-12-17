package com.marsexplorer.service;

import com.marsexplorer.model.ChangeEvent;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

@Component
public class ChangeEventPublisher {

    private static final String DESTINATION = "mars.changes";

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    public ChangeEventPublisher(JmsTemplate jmsTemplate,
                                ObjectMapper objectMapper) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    public void publish(String eventType, String entityType,
                        Long entityId, String details) {
        try {
            ChangeEvent event = new ChangeEvent(
                    eventType,
                    entityType,
                    entityId,
                    details,
                    LocalDateTime.now()
            );

            String message = objectMapper.writeValueAsString(event);

            jmsTemplate.convertAndSend(DESTINATION, message);

            System.out.println("JMS event sent: " + message);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Не удалось отправить JMS-событие", e
            );
        }
    }
}
