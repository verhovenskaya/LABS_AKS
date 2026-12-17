package com.marsexplorer.model;

import java.time.LocalDateTime;

public class ChangeEvent {

    private String eventType;
    private String entityType;
    private Long entityId;
    private String details;
    private LocalDateTime timestamp;

    public ChangeEvent() {
    }

    public ChangeEvent(String eventType, String entityType,
                       Long entityId, String details,
                       LocalDateTime timestamp) {
        this.eventType = eventType;
        this.entityType = entityType;
        this.entityId = entityId;
        this.details = details;
        this.timestamp = timestamp;
    }

    public String getEventType() {
        return eventType;
    }

    public String getEntityType() {
        return entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
