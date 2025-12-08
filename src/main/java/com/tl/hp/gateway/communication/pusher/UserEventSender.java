package com.tl.hp.gateway.communication.pusher;

import com.tl.hp.gateway.common.enums.EventType;
import com.tl.hp.gateway.communication.dto.user.UserEventMessage;
import com.tl.hp.gateway.config.kafka.KafkaProducerService;
import com.tl.hp.gateway.features.users.User;
import com.tl.hp.gateway.features.users.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class UserEventSender {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private KafkaProducerService<UserEventMessage> kafkaProducerService;

    public void sendUserEvent(EventType event, String userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty()){
            log.info("User Event: {} , user id: {}", event, userId);
            return;
        }
        UserEventMessage message = UserEventMessage.builder()
                .eventId(UUID.randomUUID().toString())
                .aggregateId(userId)
                .eventType(event)
                .timestamp(Instant.now())
                .userId(optionalUser.get().getId())
                .username(optionalUser.get().getUsername())
                .build();


        kafkaProducerService.sendMessage("user-events", message.getUserId(), message);
        log.info("User Event Sent: {} , user id: {}", event, userId);
    }
}
