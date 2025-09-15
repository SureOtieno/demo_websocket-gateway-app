package org.example.demo_websocketgatewayapp.dto;

import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {

    @Builder.Default
    private String id = UUID.randomUUID().toString();
    private String senderId;
    private String receiverId; // could also be roomId for group chats
    private String message;

    @Builder.Default
    private Instant timestamp = Instant.now();
}
