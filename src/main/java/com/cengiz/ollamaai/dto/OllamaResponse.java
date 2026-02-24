package com.cengiz.ollamaai.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OllamaResponse {

    /** Modelin ürettiği metin cevabı */
    private String response;

    /** Model adı */
    private String model;

    /** Yanıt tamamlandı mı? */
    private boolean done;

    /** Toplam süre (nanosaniye) - opsiyonel */
    private Long totalDuration;

    /** Değerlendirme token sayısı - opsiyonel */
    private Integer evalCount;
}
