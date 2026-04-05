package com.algopilot.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String userId;

    private String problemId;

    private String status; // ACTIVE, COMPLETED

    private String mode; // DSA, LLD

    private LocalDateTime startTime;

    private String interviewStage; // START, PROBLEM_UNDERSTANDING, APPROACH, OPTIMIZATION, EDGE_CASES, COMPLETED
}
