package com.dhruv.devdetective.model;

import jakarta.persistence.*;

@Entity
@Table(name = "case_files")
public class CaseFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long caseId;
    private String path;

    @Enumerated(EnumType.STRING)
    private FileKind kind;

    @Column(columnDefinition = "TEXT")
    private String content;

    private int sortOrder;

    protected CaseFile() { }

    public Long getId() { return id; }
    public Long getCaseId() { return caseId; }
    public String getPath() { return path; }
    public FileKind getKind() { return kind; }
    public String getContent() { return content; }
    public int getSortOrder() { return sortOrder; }
}