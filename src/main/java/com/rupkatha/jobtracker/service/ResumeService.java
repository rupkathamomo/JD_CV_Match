package com.rupkatha.jobtracker.service;

import com.rupkatha.jobtracker.entity.Resume;
import com.rupkatha.jobtracker.repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResumeService {

    private final ResumeRepository repository;

    public Resume saveUploadedResume(String filename, String fileType, String content) {
        Resume resume = new Resume(filename, fileType, content);
        return repository.save(resume);
    }

    public ResumeService(ResumeRepository repository) {
        this.repository = repository;
    }

    public Resume save(Resume resume) {
        return repository.save(resume);
    }

    public List<Resume> getAll() {
        return repository.findAll();
    }
}
