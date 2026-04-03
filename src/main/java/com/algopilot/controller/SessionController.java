package com.algopilot.controller;

import com.algopilot.model.Session;
import com.algopilot.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/session")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @PostMapping
    public Session createSession(@RequestBody Map<String, String> request) {

        return sessionService.createSession(
                request.get("userId"),
                request.get("problemId"),
                request.get("mode")
        );
    }
}