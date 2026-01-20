package com.example.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ResumeParserService {


public List<String> extractBullets(String resume) {
return Arrays.stream(resume.split("\\n"))
.filter(line -> line.startsWith("-") || line.startsWith("•"))
.map(String::trim)
.toList();
}
}