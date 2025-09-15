package org.example.demo_websocketgatewayapp.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse<T> {

    private String status;
    private String userMessage;
    private String msgDeveloper;
    private Object data;

}
