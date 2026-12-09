package com.dhruv.devdetective.repository;

import com.dhruv.devdetective.model.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BugRepository extends JpaRepository<Bug, Long> {
    long countByCaseId(Long caseId);
    List<Bug> findByCaseId(Long caseId);
}