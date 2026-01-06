package com.rupkatha.jobtracker.service;

import com.rupkatha.jobtracker.entity.JobDescription;
import com.rupkatha.jobtracker.repository.JobDescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobDescriptionService {

    private final JobDescriptionRepository repository;

    public JobDescriptionService(JobDescriptionRepository repository) {
        this.repository = repository;
    }

    public JobDescription save(String title, String content) {
        return repository.save(new JobDescription(title, content));
    }
    public List<JobDescription> getAll() {
        return repository.findAll();
    }
}
