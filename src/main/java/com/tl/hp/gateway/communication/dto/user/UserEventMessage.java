package com.tl.hp.gateway.communication.dto.user;

import com.tl.hp.gateway.communication.dto.BaseEvent;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;


@Data
@SuperBuilder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode(callSuper = true)
public class UserEventMessage extends BaseEvent {
    String userId;
    String username;
}
