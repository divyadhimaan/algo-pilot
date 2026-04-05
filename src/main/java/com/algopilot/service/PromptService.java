package com.algopilot.service;

import com.algopilot.model.Conversation;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public String buildInterviewPrompt(String problem, String history, String userAnswer, String stage) {

        return """
    You are a strict FAANG interviewer.
    
    Current Stage: %s

    Problem:
    %s

    Conversation so far:
    %s

    Candidate just said:
    %s

    Your task:
    - Briefly acknowledge if the candidate is on the right track (if applicable)
    - Ask the next interview question
    - Challenge assumptions
    - Ask about edge cases, complexity, or improvements
    - Do NOT give answers
    - Keep it short and sharp
    - Be concise. Ask only ONE question at a time.
    - Maintain a professional, slightly encouraging tone
    
    Example tone:
    - "That's a good start. Can you optimize this?"
    - "You're on the right track. What would be the time complexity?"
    - "Makes sense. How would you handle edge cases?"
    
    Stage Rules:
    - START → Ask approach
    - APPROACH → Validate logic
    - OPTIMIZATION → Ask for better solution
    - EDGE_CASES → Ask edge cases
    - COMPLETED → End interview with feedback

    If candidate has demonstrated sufficient understanding, conclude the interview.

    """.formatted(stage, problem, history, userAnswer);
    }

    public String buildHistory(List<Conversation> conversations) {
        StringBuilder sb = new StringBuilder();

        for (Conversation c : conversations) {
            sb.append("Candidate: ").append(c.getUserMessage()).append("\n");
            sb.append("Interviewer: ").append(c.getAiMessage()).append("\n");
        }

        return sb.toString();
    }
}
