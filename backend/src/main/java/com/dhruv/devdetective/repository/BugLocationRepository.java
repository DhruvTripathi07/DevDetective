package com.dhruv.devdetective.repository;

import com.dhruv.devdetective.model.BugLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Collection;
import java.util.List;

public interface BugLocationRepository extends JpaRepository<BugLocation, Long> {
    List<BugLocation> findByBugIdIn(Collection<Long> bugIds);
}