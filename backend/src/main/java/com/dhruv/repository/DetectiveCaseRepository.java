package com.dhruv.devdetective.repository;

import com.dhruv.devdetective.model.DetectiveCase;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DetectiveCaseRepository extends JpaRepository<DetectiveCase, Long> {
    Optional<DetectiveCase> findBySlug(String slug);
}