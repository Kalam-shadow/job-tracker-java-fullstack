package com.example.jobtracker.service;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.entity.JobApplication;
import com.example.jobtracker.repository.JobApplicationRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobApplicationService {
    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public JobApplicationResponse create(JobApplicationRequest request) {
        JobApplication job = JobApplication.builder()
                .companyName(request.getCompanyName())
                .position(request.getPosition())
                .applicationDate(request.getApplicationDate())
                .status(JobApplication.Status.valueOf(request.getStatus()))
                .notes(request.getNotes())
                .build();
        JobApplication savedApplication = repository.save(job);
        return toResponse(savedApplication);
    }

    public List<JobApplicationResponse> getAll() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
     public JobApplicationResponse getById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public JobApplicationResponse update(Long id, JobApplicationRequest request) {
        JobApplication job = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setCompanyName(request.getCompanyName());
        job.setPosition(request.getPosition());
        job.setStatus(JobApplication.Status.valueOf(request.getStatus()));
        job.setApplicationDate(request.getApplicationDate());
        job.setNotes(request.getNotes());

        return toResponse(repository.save(job));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
    private JobApplicationResponse toResponse(JobApplication job) {
        return JobApplicationResponse.builder()
                .id(job.getId())
                .companyName(job.getCompanyName())
                .position(job.getPosition())
                .status(job.getStatus().name())
                .applicationDate(job.getApplicationDate())
                .notes(job.getNotes())
                .build();
    }

}