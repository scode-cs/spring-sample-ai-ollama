package com.scode;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Spring AI using Ollama", version = "1.0",
		description = "API for Spring AI tools"))
public class OllamaAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(OllamaAiApplication.class, args);
	}

}
