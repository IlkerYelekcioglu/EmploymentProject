package com.example.employmentProject.mapper;

import com.example.employmentProject.entity.Candidate;
import com.example.employmentProject.entity.JobPosting;
import com.example.employmentProject.model.CandidateDTO;
import com.example.employmentProject.model.JobPostingDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface JobPostingMapper {

    JobPosting toEntity (JobPostingDTO jobPostingDTO);

    JobPostingDTO toDTO (JobPosting jobPosting);

    List<JobPostingDTO> toDTOList (List<JobPosting> jobPostingDTOList);

    List<JobPosting>  toEntityList (List<JobPostingDTO> jobPostingDTOList);

}
