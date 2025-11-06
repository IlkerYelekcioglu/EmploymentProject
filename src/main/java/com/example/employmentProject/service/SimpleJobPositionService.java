package com.example.employmentProject.service;

import com.example.employmentProject.entity.Company;
import com.example.employmentProject.entity.JobPosition;
import com.example.employmentProject.mapper.JobPositionMapper;
import com.example.employmentProject.model.JobPositionDTO;
import com.example.employmentProject.repository.CompanyRepository;
import com.example.employmentProject.repository.JobPositionRepository;
import com.example.employmentProject.service.base.JobPositionService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SimpleJobPositionService implements JobPositionService {

    private final JobPositionRepository jobPostingRepository;
    private final CompanyRepository companyRepository;
    private final JobPositionMapper jobPositionMapper;

    public SimpleJobPositionService(JobPositionRepository jobPostingRepository, CompanyRepository companyRepository, JobPositionMapper jobPositionMapper) {
        this.jobPostingRepository = jobPostingRepository;
        this.companyRepository = companyRepository;
        this.jobPositionMapper = jobPositionMapper;
    }


    @Override
    public JobPositionDTO create(JobPositionDTO dto) {
        JobPosition entity = new JobPosition();
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setMinimumExperienceYears(dto.getMinimumExperienceYears());
        entity.setLocation(dto.getLocation());
        entity.setSalaryRange(dto.getSalaryRange());

        if (dto.getCompanyId() != null) {
            Company company = companyRepository.findById(dto.getCompanyId())
                    .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Şirket bulunamadı: " + dto.getCompanyId()));
            entity.setCompany(company);
        }

        JobPosition saved = jobPostingRepository.save(entity);
        return jobPositionMapper.toDTO(saved);
    }
    @Override
    public JobPositionDTO update(UUID id, JobPositionDTO dto) {
        JobPosition job = jobPostingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "İlan bulunamadı: " + id));

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setMinimumExperienceYears(dto.getMinimumExperienceYears());
        job.setLocation(dto.getLocation());
        job.setSalaryRange(dto.getSalaryRange());

        if (dto.getCompanyId() != null) {
            Company company = companyRepository.findById(dto.getCompanyId())
                    .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Şirket bulunamadı: " + dto.getCompanyId()));
            job.setCompany(company);
        }

        JobPosition updated = jobPostingRepository.save(job);
        return jobPositionMapper.toDTO(updated);
    }

    @Override
    public void delete(UUID id) {
        if (!jobPostingRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Silinecek ilan bulunamadı: " + id);
        }
        jobPostingRepository.deleteById(id);
    }

    @Override
    public JobPositionDTO getById(UUID id) {
        return jobPostingRepository.findById(id)
                .map(jobPositionMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "İlan bulunamadı: " + id));
    }

    @Override
    public List<JobPositionDTO> getAll() {
        List<JobPosition> jobPostingList = jobPostingRepository.findAll();
        return jobPositionMapper.toDTOList(jobPostingList);
    }

    @Override
    public List<JobPositionDTO> findByCity(String city) {
        List<JobPosition> jobPostingList = jobPostingRepository.findByLocationContainingIgnoreCase(city);
        return jobPositionMapper.toDTOList(jobPostingList);
    }

    @Override
    public List<JobPositionDTO> findByMinimumExperienceYearsLessThanEqual(int years) {
        List<JobPosition> jobPostingList =jobPostingRepository.findByMinimumExperienceYearsLessThanEqual(years);
        return jobPositionMapper.toDTOList(jobPostingList);
    }

    @Override
    public List<JobPositionDTO> findByCompany(UUID companyId) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Şirket bulunamadı: " + companyId));
        return jobPositionMapper.toDTOList(jobPostingRepository.findByCompany(company));
    }

    @Override
     public List<JobPositionDTO> findByTitleContaining(String keyword) {

        List<JobPosition> jobPositions = jobPostingRepository.findByTitleContainingIgnoreCase(keyword);
        return jobPositionMapper.toDTOList(jobPositions);
    }

}
