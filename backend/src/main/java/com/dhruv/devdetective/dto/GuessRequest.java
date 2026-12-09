package com.dhruv.devdetective.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record GuessRequest(
        @NotNull Long fileId,
        @Min(1) int startLine,
        @Min(1) int endLine
) { }