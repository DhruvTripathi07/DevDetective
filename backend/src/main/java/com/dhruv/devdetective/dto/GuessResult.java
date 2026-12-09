package com.dhruv.devdetective.dto;

public record GuessResult(boolean hit, Long bugId, int wrongGuesses) { }