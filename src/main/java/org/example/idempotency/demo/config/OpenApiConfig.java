package org.example.idempotency.demo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Sync vs Async Orders Demo",
                version = "v1",
                description = "Demonstrates synchronous (direct) vs asynchronous (Kafka) order processing"
        )
)
public class OpenApiConfig {
}

