package com.cengiz.ollamaai.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "ollama")
public class OllamaProperties {

    /** Ollama API base URL, e.g. http://185.136.206.32:11434 */
    private String baseUrl;

    /** Model name to use, e.g. llama3, mistral, phi3 */
    private String model;

    /** HTTP read/connect timeout in seconds for Ollama requests */
    private int timeoutSeconds = 120;
}
