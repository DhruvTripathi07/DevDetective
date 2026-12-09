package com.dhruv.devdetective.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attempts")
public class Attempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long caseId;
    private int score;
    private LocalDateTime completedAt;
    private int wrongGuesses;

    protected Attempt() { }

    public Attempt(Long userId, Long caseId) {
        this.userId = userId;
        this.caseId = caseId;
    }

    public int getWrongGuesses() { return wrongGuesses; }
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getCaseId() { return caseId; }
    public int getScore() { return score; }
    public LocalDateTime getCompletedAt() { return completedAt; }
}