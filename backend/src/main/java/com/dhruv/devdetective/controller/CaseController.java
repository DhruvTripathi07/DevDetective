package com.dhruv.devdetective.controller;

import com.dhruv.devdetective.dto.CaseDetail;
import com.dhruv.devdetective.dto.CaseSummary;
import com.dhruv.devdetective.dto.FileView;
import com.dhruv.devdetective.model.DetectiveCase;
import com.dhruv.devdetective.repository.CaseFileRepository;
import com.dhruv.devdetective.repository.DetectiveCaseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
public class CaseController {

    private final DetectiveCaseRepository caseRepo;
    private final CaseFileRepository fileRepo;

    public CaseController(DetectiveCaseRepository caseRepo, CaseFileRepository fileRepo) {
        this.caseRepo = caseRepo;
        this.fileRepo = fileRepo;
    }

    @GetMapping
    public List<CaseSummary> list() {
        return caseRepo.findAll().stream()
                .sorted((a, b) -> Integer.compare(a.getSortOrder(), b.getSortOrder()))
                .map(c -> new CaseSummary(c.getSlug(), c.getTitle()))
                .toList();
    }

    @GetMapping("/{slug}")
    public CaseDetail detail(@PathVariable String slug) {
        DetectiveCase c = caseRepo.findBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        List<FileView> files = fileRepo.findByCaseIdOrderBySortOrder(c.getId()).stream()
                .map(f -> new FileView(
                        f.getId(),
                        f.getPath(),
                        f.getKind().name(),
                        List.of(f.getContent().split("\\R", -1))))
                .toList();

        return new CaseDetail(c.getSlug(), c.getTitle(), c.getReport(), files);
    }
}