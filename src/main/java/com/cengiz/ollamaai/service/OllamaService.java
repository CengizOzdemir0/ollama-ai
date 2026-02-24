package com.cengiz.ollamaai.service;

import com.cengiz.ollamaai.config.OllamaProperties;
import com.cengiz.ollamaai.dto.OllamaRequest;
import com.cengiz.ollamaai.dto.OllamaResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class OllamaService {

    private final RestTemplate restTemplate;
    private final OllamaProperties ollamaProperties;

    /**
     * Verilen prompt'u Ollama API'sine gönderir ve model cevabını döndürür.
     *
     * @param prompt Kullanıcının girdiği soru/istek
     * @return Modelin ürettiği metin cevabı
     */
    public String generate(String prompt) {
        String url = ollamaProperties.getBaseUrl() + "/api/generate";

        OllamaRequest requestBody = new OllamaRequest(ollamaProperties.getModel(), prompt);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<OllamaRequest> entity = new HttpEntity<>(requestBody, headers);

        log.info("Ollama API isteği gönderiliyor → model: {}, url: {}", ollamaProperties.getModel(), url);

        try {
            ResponseEntity<OllamaResponse> response = restTemplate.postForEntity(
                    url, entity, OllamaResponse.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                String result = response.getBody().getResponse();
                log.info("Ollama API yanıt döndürdü ({} karakter)", result != null ? result.length() : 0);
                return result;
            } else {
                log.warn("Ollama API beklenmedik yanıt: {}", response.getStatusCode());
                return "Sunucudan beklenmedik bir yanıt alındı: " + response.getStatusCode();
            }

        } catch (ResourceAccessException e) {
            log.error("Ollama API'ye bağlanılamadı: {}", e.getMessage());
            return "⚠️ Ollama sunucusuna bağlanılamadı. Sunucunun çalıştığından ve IP/port ayarlarının doğru olduğundan emin olun.";
        } catch (Exception e) {
            log.error("Ollama API hatası: {}", e.getMessage(), e);
            return "⚠️ Bir hata oluştu: " + e.getMessage();
        }
    }
}
