package org.example.demo_websocketgatewayapp.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse<T> {

    private String status;
    private String userMessage;
    private String msgDeveloper;
    private Object data;
    private String token;
}
