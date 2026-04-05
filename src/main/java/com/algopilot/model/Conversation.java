package com.algopilot.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String sessionId;

    @Column(length = 5000)
    private String userMessage;

    @Column(length = 5000)
    private String aiMessage;

    private LocalDateTime timestamp;
}
