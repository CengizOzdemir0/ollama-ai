package com.cengiz.ollamaai.controller;

import com.cengiz.ollamaai.service.OllamaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@Controller
@RequiredArgsConstructor
public class ChatController {

    private final OllamaService ollamaService;

    /**
     * Ana sayfa
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * Kullanıcıdan gelen prompt'u Ollama'ya iletir ve cevabı sayfaya döner.
     *
     * @param prompt Kullanıcının girdiği metin
     * @param model  Thymeleaf model nesnesi
     * @return index template
     */
    @PostMapping("/chat")
    public String chat(@RequestParam("prompt") String prompt, Model model) {
        log.info("Gelen soru: {}", prompt);

        if (prompt == null || prompt.trim().isEmpty()) {
            model.addAttribute("error", "Lütfen bir soru girin.");
            return "index";
        }

        String response = ollamaService.generate(prompt.trim());

        model.addAttribute("prompt", prompt.trim());
        model.addAttribute("response", response);

        return "index";
    }
}
