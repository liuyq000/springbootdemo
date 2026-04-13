package org.demo.dataimp;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.demo.entity.UserMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MessageConsumer {

//    @KafkaListener(topics = "user-topic", groupId = "my-group", concurrency = "3")
//    public void consume(ConsumerRecord<String, UserMessage> record, Acknowledgment ack) {
//        log.info("Received: key={}, value={}, partition={}, offset={}",
//                record.key(),
//                record.value(),
//                record.partition(),
//                record.offset());
//
//        // 模拟业务处理
//        ack.acknowledge(); // 手动提交offset
//    }
}