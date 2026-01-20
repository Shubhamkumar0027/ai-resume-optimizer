package com.example.demo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

@Service
public class ATSScoreService {


public int calculateScore(String resume, String jd) {
Set<String> resumeWords = new HashSet<>(Arrays.asList(resume.toLowerCase().split("\\W+")));
Set<String> jdWords = new HashSet<>(Arrays.asList(jd.toLowerCase().split("\\W+")));


jdWords.retainAll(resumeWords);
return (int) ((jdWords.size() / (double) jdWords.size()) * 100);
}
}