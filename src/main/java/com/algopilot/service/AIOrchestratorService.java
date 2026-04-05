package com.algopilot.service;

import com.algopilot.model.Feedback;
import com.algopilot.model.Submission;
import com.algopilot.repository.FeedbackRepository;
import com.algopilot.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class AIOrchestratorService {

    @Autowired
    private PromptService promptService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProblemService problemService;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    public String generateHint(String problemId, String code, int level) {
        var problem = problemService.getProblemById(problemId);

        String prompt = promptService.buildHintPrompt(
                problem.getDescription(),
                code,
                level
        );

        return aiService.callLLM(prompt);
    }

    public Map<String, Object> evaluateSubmission(String problemId, String code, String sessionId) {

        var problem = problemService.getProblemById(problemId);

        Submission submission = new Submission();
        submission.setSessionId(sessionId);
        submission.setCode(code);
        submission.setTimestamp(LocalDateTime.now());

        submission = submissionRepository.save(submission);

        String prompt = promptService.buildEvaluationPrompt(
                problem.getDescription(),
                code
        );

        String response = aiService.callLLM(prompt);

        Feedback feedback = new Feedback();
        feedback.setSubmissionId(submission.getId());
        feedback.setType("REVIEW");
        feedback.setContent(response);

        feedbackRepository.save(feedback);

        return Map.of(
                "submissionId", submission.getId(),
                "feedback", response
        );
    }
}