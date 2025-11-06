package com.example.employmentProject.service;

import com.example.employmentProject.entity.Company;
import com.example.employmentProject.mapper.CompanyMapper;
import com.example.employmentProject.model.CompanyDTO;
import com.example.employmentProject.repository.CompanyRepository;
import com.example.employmentProject.service.base.CompanyService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SimpleCompanyService implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    public SimpleCompanyService(CompanyRepository companyRepository, CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }

    @Override
    public CompanyDTO create(CompanyDTO companyDTO) {

        Company companyEntitySave = companyMapper.toEntity(companyDTO);
        Company savedEntity = companyRepository.save(companyEntitySave);
        return companyMapper.toDTO(savedEntity);
    }

    @Override
    public CompanyDTO getById(UUID id) {
        return companyRepository.findById(id).map(companyMapper::toDTO).orElse(null);
    }

    @Override
    public List<CompanyDTO> getAll() {
        List<Company> company = companyRepository.findAll();
        return companyMapper.toDTOList(company);
    }

    @Override
    public CompanyDTO update(CompanyDTO companyDTO,UUID id) {
     Company company = companyRepository.findById(id).orElseThrow(()-> new RuntimeException("Şirket Id'si bulunamadı"+ id));

     company.setCompanyName(companyDTO.getCompanyName());
     company.setAddress(companyDTO.getAddress());
     company.setEmail(companyDTO.getEmail());
     company.setPhone(companyDTO.getPhone());
     company.setCity(companyDTO.getCity());

     Company updatedCompany = companyRepository.save(company);
     return companyMapper.toDTO(updatedCompany);
    }

    @Override
    public void delete(UUID id) {
        if(!companyRepository.existsById(id)){
            throw new ResponseStatusException(NOT_FOUND, "Silinecek şirket bulunamadı: " + id);
        }
      companyRepository.deleteById(id);
    }


    @Override
    public CompanyDTO findByEmail(String email) {
        Company company = companyRepository.findByEmail(email);
        return company != null ? companyMapper.toDTO(company) : null;
    }

    @Override
    public boolean existsByCompanyName(String name) {
        return companyRepository.existsByCompanyName(name);
    }

    @Override
    public List<CompanyDTO> findByCompanyNameContaining(String keyword){
        List<Company> company = companyRepository.findByCompanyNameContainingIgnoreCase(keyword);
        return companyMapper.toDTOList(company);
    }

    @Override
    public List<CompanyDTO> findByCity(String city){
        List<Company> company = companyRepository.findByCity(city);
        return companyMapper.toDTOList(company);
    }
}
