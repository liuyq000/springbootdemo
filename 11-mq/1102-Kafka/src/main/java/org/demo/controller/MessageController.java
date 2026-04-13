package org.demo.controller;

import lombok.RequiredArgsConstructor;
import org.demo.dataimp.MessageProducer;
import org.demo.entity.UserMessage;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
@RequiredArgsConstructor
public class MessageController {

    private final MessageProducer producer;

    @PostMapping("/send")
    public String send(@RequestBody UserMessage message) {
        message.setTimestamp(System.currentTimeMillis());
        producer.send(message);
        return "Message sent: " + message;
    }
}