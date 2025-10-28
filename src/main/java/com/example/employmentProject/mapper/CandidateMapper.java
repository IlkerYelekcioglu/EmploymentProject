package com.example.employmentProject.mapper;

import com.example.employmentProject.entity.Candidate;
import com.example.employmentProject.entity.Role;
import com.example.employmentProject.model.CandidateDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CandidateMapper {

    Candidate toEntity (CandidateDTO candidateDTO);

    CandidateDTO toDTO (Candidate candidate);

    List<CandidateDTO> toDTOList (List<Candidate> candidateList);

    List<Candidate>  toEntityList (List<CandidateDTO> candidateDTOList);

}
