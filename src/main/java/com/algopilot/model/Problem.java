package com.algopilot.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String title;

    @Column(length = 5000)
    private String description;

    private String difficulty;

    private String tags; // comma-separated for now
}
