package com.tl.hp.gateway.communication.dto;

import com.tl.hp.gateway.common.enums.EventType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Setter
@Getter
@SuperBuilder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public abstract class BaseEvent {
    String eventId;
    @Enumerated(EnumType.STRING)
    EventType eventType;
    String aggregateId;
    Instant timestamp;
}
