package com.example.exam;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class examController {

    static final List<String> TIPS = List.of(
        "Never commit secrets: use environment variables or a secret manager.",
        "Scan your container images before you ship them.",
        "Run containers as a non-root user.",
        "Keep dependencies updated: most breaches use known CVEs.",
        "Apply least privilege to every token and service account.",
        "Fail the pipeline early: security checks belong before deploy.",
        "Use a linter to catch common security issues.",
        "Use a dependency scanner to catch known vulnerabilities."
    );

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("service", "tip-api", "status", "up");
    }

    @GetMapping("/tip")
    public Map<String, String> tip() {
        String tip = TIPS.get(ThreadLocalRandom.current().nextInt(TIPS.size()));
        return Map.of("tip", tip);
    }
}