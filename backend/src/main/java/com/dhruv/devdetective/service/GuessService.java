package com.dhruv.devdetective.service;

import com.dhruv.devdetective.dto.GuessRequest;
import com.dhruv.devdetective.dto.GuessResult;
import com.dhruv.devdetective.model.Attempt;
import com.dhruv.devdetective.model.Bug;
import com.dhruv.devdetective.model.BugLocation;
import com.dhruv.devdetective.repository.AttemptRepository;
import com.dhruv.devdetective.repository.BugLocationRepository;
import com.dhruv.devdetective.repository.BugRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GuessService {

    private static final int MAX_SPAN = 5;

    private final AttemptRepository attemptRepo;
    private final BugRepository bugRepo;
    private final BugLocationRepository locationRepo;

    public GuessService(AttemptRepository attemptRepo,
                        BugRepository bugRepo,
                        BugLocationRepository locationRepo) {
        this.attemptRepo = attemptRepo;
        this.bugRepo = bugRepo;
        this.locationRepo = locationRepo;
    }

    public GuessResult guess(Long userId, Long attemptId, GuessRequest req) {
        Attempt attempt = attemptRepo.findById(attemptId)
                .filter(a -> a.getUserId().equals(userId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (attempt.getCompletedAt() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This attempt is already finished");
        }

        int span = req.endLine() - req.startLine() + 1;
        if (span < 1 || span > MAX_SPAN) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Select between 1 and " + MAX_SPAN + " lines");
        }

        List<Long> bugIds = bugRepo.findByCaseId(attempt.getCaseId()).stream()
                .map(Bug::getId)
                .toList();

        List<Long> hits = locationRepo.findByBugIdIn(bugIds).stream()
                .filter(l -> l.getFileId().equals(req.fileId()))
                .filter(l -> req.startLine() <= l.getEndLine() && req.endLine() >= l.getStartLine())
                .map(BugLocation::getBugId)
                .distinct()
                .toList();

        if (hits.size() > 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Your selection spans more than one suspect. Narrow it down.");
        }
        if (hits.size() == 1) {
            return new GuessResult(true, hits.get(0), attempt.getWrongGuesses());
        }

        attemptRepo.addWrongGuess(attempt.getId());
        return new GuessResult(false, null, attempt.getWrongGuesses() + 1);
    }
}
