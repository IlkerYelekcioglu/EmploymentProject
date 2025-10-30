package com.example.employmentProject.mapper;

import com.example.employmentProject.entity.JobPosition;
import com.example.employmentProject.model.JobPositionDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface JobPositionMapper {

    JobPosition toEntity (JobPositionDTO jobPostingDTO);

    JobPositionDTO toDTO (JobPosition jobPosting);

    List<JobPositionDTO> toDTOList (List<JobPosition> jobPostingDTOList);

    List<JobPosition>  toEntityList (List<JobPositionDTO> jobPostingDTOList);

}
