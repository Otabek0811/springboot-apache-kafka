package com.kafka.consumer.kafka.consumer;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class WikimediaConsumer {

    @KafkaListener(topics = "wikimedia-stream",groupId = "springboot-group")
    public void consume(String message) {
        log.info("Received message: {}", message);
    }
}
