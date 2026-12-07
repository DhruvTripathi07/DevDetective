package com.dhruv.devdetective.dto;

import java.util.List;

public record CaseDetail(String slug, String title, String report, List<FileView> files) { }