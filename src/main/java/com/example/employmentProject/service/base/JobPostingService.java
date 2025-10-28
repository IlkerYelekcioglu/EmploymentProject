package com.example.employmentProject.service.base;

import com.example.employmentProject.model.JobPostingDTO;

import java.util.List;
import java.util.UUID;

public interface JobPostingService {
    JobPostingDTO create(JobPostingDTO dto);

    JobPostingDTO update(UUID id, JobPostingDTO dto);

    void delete(UUID id);

    JobPostingDTO getById(UUID id);

    List<JobPostingDTO> getAll();

    List<JobPostingDTO> findByCity(String city);

    List<JobPostingDTO> findByExperienceRequiredGreaterThanEqual(int years);

    List<JobPostingDTO> findByCompany(UUID companyId);
}
