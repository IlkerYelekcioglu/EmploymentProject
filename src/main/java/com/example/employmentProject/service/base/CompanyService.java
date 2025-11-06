package com.example.employmentProject.service.base;

import com.example.employmentProject.model.CompanyDTO;

import java.util.List;
import java.util.UUID;

public interface CompanyService {

    CompanyDTO create(CompanyDTO companyDTO);

    CompanyDTO getById(UUID id);

    List<CompanyDTO> getAll();

    CompanyDTO update(CompanyDTO companyDTO,UUID id);

    void delete(UUID id);


    CompanyDTO findByEmail(String email);

    boolean existsByCompanyName(String name);

    List<CompanyDTO> findByCompanyNameContaining(String keyword);

    List<CompanyDTO> findByCity(String city);
}
