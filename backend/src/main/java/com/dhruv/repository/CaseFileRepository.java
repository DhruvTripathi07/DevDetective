package com.dhruv.devdetective.repository;

import com.dhruv.devdetective.model.CaseFile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CaseFileRepository extends JpaRepository<CaseFile, Long> {
    List<CaseFile> findByCaseIdOrderBySortOrder(Long caseId);
}