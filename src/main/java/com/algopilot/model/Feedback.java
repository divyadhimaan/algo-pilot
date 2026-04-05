package com.algopilot.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String submissionId;

    private String type; // REVIEW

    @Column(length = 5000)
    private String content;
}
