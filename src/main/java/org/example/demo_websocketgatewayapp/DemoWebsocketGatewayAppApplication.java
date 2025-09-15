package org.example.demo_websocketgatewayapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class
})
public class DemoWebsocketGatewayAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoWebsocketGatewayAppApplication.class, args);
    }

}
