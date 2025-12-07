package com.tl.hp.gateway.config.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutionException;

import static java.util.Objects.isNull;

@Configuration
@Slf4j
public class KafkaTopic {
    @Value("${spring.kafka.bootstrap-servers:localhost:9092}")
    private String bootstrapServers;

    @Value("${app.kafka.topics}")
    private String topics;


    @Bean
    public List<NewTopic> myTopic() {

        if (isNull(topics) || topics.isBlank()) {
            return new ArrayList<>();
        }

        Properties props = new Properties();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        List<String> topicList = List.of(topics.split(","));
        List<NewTopic> newTopics = new ArrayList<>();
        for (String topic : topicList) {
            if (!topic.trim().isBlank()) {
                try (AdminClient admin = AdminClient.create(props)) {
                    NewTopic newTopic = new NewTopic(topic.trim(), 1, (short) 1);
                    admin.createTopics(Collections.singletonList(newTopic)).all().get();
                    newTopics.add(newTopic);
                    log.info("Topic {} done created", topic.trim());
                } catch (InterruptedException | ExecutionException e) {
                    log.info("Error created Topic {}, error: {}", topic.trim(), e.getMessage());
                }
            }

        }
        return newTopics;
    }
}