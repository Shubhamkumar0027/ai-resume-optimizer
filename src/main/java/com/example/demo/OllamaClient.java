package com.example.demo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OllamaClient {

    @Value("${ollama.base-url}")
    private String baseUrl;

    @Value("${ollama.model}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<String> rewriteBullets(List<String> bullets) {

        String prompt = """
You are an ATS resume optimization engine.
Rules:
- Improve wording only
- Do NOT add fake experience
- Rewrite bullets professionally
Return plain text bullets only.

Bullets:
""" + String.join("\n", bullets);

        Map<String, Object> request = Map.of(
                "model", model,
                "prompt", prompt,
                "stream", false
        );

        Map response = restTemplate.postForObject(
                baseUrl + "/api/generate",
                request,
                Map.class
        );

        return List.of(response.get("response").toString().split("\n"));
    }
}
