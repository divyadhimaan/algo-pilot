package com.algopilot.controller;

import com.algopilot.model.Feedback;
import com.algopilot.model.Submission;
import com.algopilot.repository.ConversationRepository;
import com.algopilot.repository.FeedbackRepository;
import com.algopilot.repository.SubmissionRepository;
import com.algopilot.service.AIService;
import com.algopilot.service.InterviewService;
import com.algopilot.service.ProblemService;
import com.algopilot.service.PromptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private PromptService promptService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProblemService problemService;

    @Autowired
    private InterviewService interviewService;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private ConversationRepository conversationRepository;

    @PostMapping("/hint")
    public Map<String, String> getHint(@RequestBody Map<String, Object> request) {

        String problemId = (String) request.get("problemId");
        String code = (String) request.get("code");
        int level = (int) request.get("hintLevel");

        var problem = problemService.getProblemById(problemId);

        String prompt = promptService.buildHintPrompt(
                problem.getDescription(),
                code,
                level
        );

        String response = aiService.callLLM(prompt);

        return Map.of("hint", response);
    }

    @PostMapping("/evaluate")
    public Map<String, Object> evaluate(@RequestBody Map<String, Object> request){
        String problemId = (String) request.get("problemId");
        String code = (String) request.get("code");
        String sessionId = (String) request.get("sessionId");

        var problem = problemService.getProblemById(problemId);

        // Save submission
        Submission submission = new Submission();
        submission.setSessionId(sessionId);
        submission.setCode(code);
        submission.setTimestamp(LocalDateTime.now());

        submission = submissionRepository.save(submission);

        // Generate prompt
        String prompt = promptService.buildEvaluationPrompt(
                problem.getDescription(),
                code
        );

        // Call AI
        String response = aiService.callLLM(prompt);

        // Save feedback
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

    @PostMapping("/interview")
    public Map<String, String> interview(@RequestBody Map<String, String> request) {

        return interviewService.handleInterview(
                request.get("sessionId"),
                request.get("problemId"),
                request.get("answer")
        );
    }
}