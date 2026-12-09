package com.dhruv.devdetective.controller;

import com.dhruv.devdetective.dto.GuessRequest;
import com.dhruv.devdetective.dto.GuessResult;
import com.dhruv.devdetective.service.GuessService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/attempts/{attemptId}")
public class GuessController {

    private final GuessService guessService;

    public GuessController(GuessService guessService) {
        this.guessService = guessService;
    }

    @PostMapping("/guess")
    public GuessResult guess(@PathVariable Long attemptId,
                             @Valid @RequestBody GuessRequest request,
                             Principal principal) {
        return guessService.guess(Long.valueOf(principal.getName()), attemptId, request);
    }
}