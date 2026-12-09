package com.dhruv.devdetective.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bugs")
public class Bug {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long caseId;
    private String title;

    @Column(columnDefinition = "TEXT")
    private String cause;

    @Column(columnDefinition = "TEXT")
    private String fix;

    protected Bug() { }

    public Long getId() { return id; }
    public Long getCaseId() { return caseId; }
    public String getTitle() { return title; }
    public String getCause() { return cause; }
    public String getFix() { return fix; }
}