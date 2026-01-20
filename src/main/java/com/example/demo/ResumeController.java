package com.example.demo;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin
public class ResumeController {


private final ResumeParserService parser;
private final ATSScoreService scorer;
private final OllamaClient ollama;


public ResumeController(ResumeParserService parser, ATSScoreService scorer, OllamaClient ollama) {
this.parser = parser;
this.scorer = scorer;
this.ollama = ollama;
}


@PostMapping("/optimize")
public Map<String, Object> optimize(@RequestBody ResumeRequest request) {
List<String> bullets = parser.extractBullets(request.getResumeText());
List<String> optimized = ollama.rewriteBullets(bullets);
int score = scorer.calculateScore(request.getResumeText(), request.getJobDescription());
return Map.of(
"atsScore", score,
"optimizedBullets", optimized
);
}
}