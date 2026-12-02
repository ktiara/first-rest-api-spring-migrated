package pl.edu.vistula.first_rest_api_spring;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(info = @Info(
        title = "FirstRestAPI",
        version = "v1",
        description = "REST API for creating, reading, updating, and deleting products."
))
@SpringBootApplication
public class FirstRestApiSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstRestApiSpringApplication.class, args);
    }
}