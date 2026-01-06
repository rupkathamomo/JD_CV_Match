package com.rupkatha.jobtracker.repository;

import com.rupkatha.jobtracker.entity.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
}
