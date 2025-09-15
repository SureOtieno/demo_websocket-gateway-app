package org.example.demo_websocketgatewayapp.kafka.listeners;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.demo_websocketgatewayapp.dto.ChatMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChatMessageListener {
    private final SimpMessagingTemplate messagingTemplate;

    @KafkaListener(
            topics = "chat_messages",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onChatMessage(ChatMessage message) {
        log.info("Kafka delivered chat: {}", message);
        // Forward to WebSocket subscribers
        messagingTemplate.convertAndSend("/topic/messages", message.getMessage());
    }
}
