package com.dhruv.devdetective.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bug_locations")
public class BugLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bugId;
    private Long fileId;
    private int startLine;
    private int endLine;

    protected BugLocation() { }

    public Long getBugId() { return bugId; }
    public Long getFileId() { return fileId; }
    public int getStartLine() { return startLine; }
    public int getEndLine() { return endLine; }
}