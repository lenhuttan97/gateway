package com.tl.hp.gateway.config.kafka;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class KafkaProducerService<T> {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendMessage(String topic, String key, T message) {
        try{
            kafkaTemplate.send(topic, key, message);
        } catch (Exception exception){
            log.info("SEND MESSAGE FAILED TOPIC: {} KEY: {} MESSAGE {}", topic, key, message);
            log.error("Exception: ", exception);
        }

    }
}
