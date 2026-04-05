package com.algopilot.service;

import com.algopilot.model.Conversation;
import com.algopilot.model.Problem;
import com.algopilot.repository.ConversationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class InterviewService {

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private PromptService promptService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProblemService problemService;

    public Map<String, String> handleInterview(String sessionId, String problemId, String userAnswer) {

        Problem problem = problemService.getProblemById(problemId);

        // fetch history
        List<Conversation> historyList =
                conversationRepository.findBySessionIdOrderByTimestampAsc(sessionId);

        String history = promptService.buildHistory(historyList);

        // determine stage
        String stage = determineStage(historyList.size());

        // termination check
        if (stage.equals("COMPLETED")) {
            return Map.of("message", "Interview completed. Great job!");
        }

        // build prompt
        String prompt = promptService.buildInterviewPrompt(
                problem.getDescription(),
                history,
                userAnswer,
                stage
        );

        // call AI
        String aiResponse = aiService.callLLM(prompt);

        // save conversation
        Conversation convo = new Conversation();
        convo.setSessionId(sessionId);
        convo.setUserMessage(userAnswer);
        convo.setAiMessage(aiResponse);
        convo.setTimestamp(LocalDateTime.now());

        conversationRepository.save(convo);

        return Map.of("question", aiResponse);
    }

    private String determineStage(int count) {
        if (count < 2) return "START";
        else if (count < 4) return "APPROACH";
        else if (count < 6) return "OPTIMIZATION";
        else if (count < 8) return "EDGE_CASES";
        else return "COMPLETED";
    }
}