package com.dhruv.devdetective.controller;

import com.dhruv.devdetective.dto.AttemptView;
import com.dhruv.devdetective.model.Attempt;
import com.dhruv.devdetective.model.DetectiveCase;
import com.dhruv.devdetective.repository.AttemptRepository;
import com.dhruv.devdetective.repository.BugRepository;
import com.dhruv.devdetective.repository.DetectiveCaseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

@RestController
@RequestMapping("/api/cases/{slug}/attempts")
public class AttemptController {

    private final DetectiveCaseRepository caseRepo;
    private final BugRepository bugRepo;
    private final AttemptRepository attemptRepo;

    public AttemptController(DetectiveCaseRepository caseRepo,
                             BugRepository bugRepo,
                             AttemptRepository attemptRepo) {
        this.caseRepo = caseRepo;
        this.bugRepo = bugRepo;
        this.attemptRepo = attemptRepo;
    }

    @PostMapping
    public AttemptView start(@PathVariable String slug, Principal principal) {
        Long userId = Long.valueOf(principal.getName());
        DetectiveCase c = caseRepo.findBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Attempt attempt = attemptRepo
                .findFirstByUserIdAndCaseIdAndCompletedAtIsNull(userId, c.getId())
                .orElseGet(() -> attemptRepo.save(new Attempt(userId, c.getId())));

        return new AttemptView(attempt.getId(), c.getSlug(), bugRepo.countByCaseId(c.getId()));
    }
}
