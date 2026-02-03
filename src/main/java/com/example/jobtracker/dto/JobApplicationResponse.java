package com.example.jobtracker.dto;
import java.time.LocalDate;
import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class JobApplicationResponse {
    private Long id;
    private String companyName;
    private String position;
    private LocalDate applicationDate;
    private String status; // Should match JobApplication.Status enum values
    private String notes;
}