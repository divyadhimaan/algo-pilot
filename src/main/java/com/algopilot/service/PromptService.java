package com.algopilot.service;

import org.springframework.stereotype.Service;

@Service
public class PromptService {

    public String buildHintPrompt(String problem, String code, int level) {

        String base = """
        You are a strict DSA interviewer.

        Problem:
        %s

        User Code:
        %s
        """.formatted(problem, code);

        return switch (level) {
            case 1 -> base + "\nGive a high-level conceptual hint ONLY.";
            case 2 -> base + "\nGive a directional hint. Do NOT give full solution.";
            case 3 -> base + "\nGive pseudo-code level hint. Still no full solution.";
            default -> base;
        };
    }

    public String buildEvaluationPrompt(String problem, String code) {

        return """
    You are a strict FAANG interviewer.

    Problem:
    %s

    Candidate Code:
    %s

    Evaluate:
    1. Correctness
    2. Time Complexity
    3. Space Complexity
    4. Edge Cases Missing
    5. Code Quality

    Return response in this JSON format:
    {
      "correctness": "...",
      "timeComplexity": "...",
      "spaceComplexity": "...",
      "edgeCases": "...",
      "codeQuality": "..."
    }
    """.formatted(problem, code);
    }
}
