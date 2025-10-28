package com.example.employmentProject.mapper;

import com.example.employmentProject.entity.Company;
import com.example.employmentProject.model.CompanyDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CompanyMapper {

    Company toEntity (CompanyDTO companyDTO);

    CompanyDTO toDTO (Company company);

    List<CompanyDTO> toDTOList (List<Company> companyList);

    List<Company>  toEntityList (List<CompanyDTO> companyDTOList);
}
