package com.algopilot.service;

import com.algopilot.model.Session;
import com.algopilot.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    public Session createSession(String userId, String problemId, String mode) {

        Session session = new Session();
        session.setUserId(userId);
        session.setProblemId(problemId);
        session.setMode(mode);
        session.setStatus("ACTIVE");
        session.setStartTime(LocalDateTime.now());

        return sessionRepository.save(session);
    }
}
