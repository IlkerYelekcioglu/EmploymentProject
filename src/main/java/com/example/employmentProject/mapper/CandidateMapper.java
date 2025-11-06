package com.example.employmentProject.mapper;

import com.example.employmentProject.entity.Candidate;
import com.example.employmentProject.model.CandidateDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CandidateMapper {

    CandidateMapper INSTANCE = Mappers.getMapper(CandidateMapper.class);

    @Mapping(target = "appliedPositionId", source = "appliedPosition.id")
    @Mapping(target = "companyId", source = "company.id")
    CandidateDTO toDTO(Candidate candidate);

    @Mapping(target = "appliedPosition", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Candidate toEntity(CandidateDTO dto);

    List<CandidateDTO> toDTOList(List<Candidate> candidates);
    List<Candidate> toEntityList(List<CandidateDTO> dtos);

}
