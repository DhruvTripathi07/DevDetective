package com.dhruv.devdetective.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cases")
public class DetectiveCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String slug;
    private String title;

    @Column(columnDefinition = "TEXT")
    private String report;

    private int sortOrder;

    protected DetectiveCase() { }

    public Long getId() { return id; }
    public String getSlug() { return slug; }
    public String getTitle() { return title; }
    public String getReport() { return report; }
    public int getSortOrder() { return sortOrder; }
}