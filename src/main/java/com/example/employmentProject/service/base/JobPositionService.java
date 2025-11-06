package com.example.employmentProject.service.base;

import com.example.employmentProject.model.JobPositionDTO;

import java.util.List;
import java.util.UUID;

public interface JobPositionService {
    JobPositionDTO create(JobPositionDTO dto);

    JobPositionDTO update(UUID id, JobPositionDTO dto);

    void delete(UUID id);

    JobPositionDTO getById(UUID id);

    List<JobPositionDTO> getAll();

    List<JobPositionDTO> findByCity(String city);

    List<JobPositionDTO> findByMinimumExperienceYearsLessThanEqual(int years);

    List<JobPositionDTO> findByCompany(UUID companyId);

    List<JobPositionDTO> findByTitleContaining(String keyword);
}
