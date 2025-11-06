package com.example.employmentProject.service.base;

import com.example.employmentProject.enums.MilitaryStatus;
import com.example.employmentProject.model.CandidateDTO;

import java.util.List;
import java.util.UUID;

public interface CandidateService {
    CandidateDTO create(CandidateDTO dto);

    CandidateDTO update(UUID id, CandidateDTO dto);

    void delete(UUID id);

    CandidateDTO getById(UUID id);

    List<CandidateDTO> getAll();

    List<CandidateDTO> findByExperienceGreaterThanEqual(int years);

    List<CandidateDTO> findByMilitaryService(MilitaryStatus militaryStatus);
}
