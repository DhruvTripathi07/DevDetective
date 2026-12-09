package com.dhruv.devdetective.repository;

import com.dhruv.devdetective.model.Attempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface AttemptRepository extends JpaRepository<Attempt, Long> {

    Optional<Attempt> findFirstByUserIdAndCaseIdAndCompletedAtIsNull(Long userId, Long caseId);

    @Modifying
    @Transactional
    @Query("update Attempt a set a.wrongGuesses = a.wrongGuesses + 1 where a.id = :id")
    int addWrongGuess(@Param("id") Long id);
}
