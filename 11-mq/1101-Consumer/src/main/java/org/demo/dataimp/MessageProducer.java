package org.demo.dataimp;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.demo.entity.UserMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MessageProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "user-topic";

    public void send(UserMessage message) {
        kafkaTemplate.send(TOPIC, message.getUserId(), message);
        log.info("Sent: {}", message);
    }
}