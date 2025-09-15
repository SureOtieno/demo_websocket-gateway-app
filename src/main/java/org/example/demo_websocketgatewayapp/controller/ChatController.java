package org.example.demo_websocketgatewayapp.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.demo_websocketgatewayapp.dto.ChatMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Slf4j
@Controller
@RequiredArgsConstructor
public class ChatController {

    private final KafkaTemplate<String, ChatMessage> kafkaChatTemplate;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(ChatMessage message) {
        log.info("WebSocket received: {}", message);
        // Push message to Kafka
        kafkaChatTemplate.send("chat_messages", message.getId(), message);
    }
}

