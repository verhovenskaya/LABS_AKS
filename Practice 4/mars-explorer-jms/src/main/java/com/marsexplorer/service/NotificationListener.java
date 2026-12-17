package com.marsexplorer.service;

import com.marsexplorer.model.ChangeEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class NotificationListener {

    private final JavaMailSender mailSender;
    private final ObjectMapper objectMapper;

    @Value("${spring.mail.username:}")
    private String senderEmail;

    @Value("${app.notification.email:}")
    private String recipientEmail;

    public NotificationListener(
            JavaMailSender mailSender,
            ObjectMapper objectMapper) {
        this.mailSender = mailSender;
        this.objectMapper = objectMapper;
    }

    @JmsListener(
            destination = "mars.changes",
            id = "notificationListener"
    )
    public void receiveMessage(String message) {
        try {
            ChangeEvent event =
                    objectMapper.readValue(message, ChangeEvent.class);

            // Уведомления отправляются только об изменениях марсоходов.
            if (!"Rover".equals(event.getEntityType())) {
                return;
            }

            if (event.getEventType() == null
                    || !event.getEventType().matches("INSERT|UPDATE|DELETE")
                    || event.getEntityId() == null) {
                throw new IllegalArgumentException(
                        "Некорректное событие изменения марсохода");
            }

            SimpleMailMessage email = new SimpleMailMessage();
            email.setFrom(senderEmail);
            email.setTo(recipientEmail);
            email.setSubject(
                    "Mars Explorer: изменение марсохода #" + event.getEntityId()
            );

            email.setText(
                    "В системе Mars Explorer произошло изменение марсохода.\n\n"
                    + "Тип события: " + event.getEventType() + "\n"
                    + "Сущность: " + event.getEntityType() + "\n"
                    + "ID: " + event.getEntityId() + "\n"
                    + "Описание: " + event.getDetails() + "\n"
                    + "Дата и время: " + event.getTimestamp()
            );

            mailSender.send(email);

            System.out.println(
                    "Email notification sent for Rover #" + event.getEntityId()
            );

        } catch (Exception e) {
            System.err.println(
                    "Не удалось обработать уведомление: " + e.getMessage()
            );
            throw new IllegalStateException(
                    "Ошибка обработки уведомления", e
            );
        }
    }
}
