package com.cengiz.ollamaai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class OllamaAiApplication {
    public static void main(String[] args) {
        SpringApplication.run(OllamaAiApplication.class, args);
    }
}
