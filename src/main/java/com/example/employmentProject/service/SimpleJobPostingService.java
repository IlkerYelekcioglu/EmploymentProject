package com.example.employmentProject.service;

import com.example.employmentProject.entity.Company;
import com.example.employmentProject.entity.JobPosting;
import com.example.employmentProject.mapper.JobPostingMapper;
import com.example.employmentProject.model.JobPostingDTO;
import com.example.employmentProject.repository.CompanyRepository;
import com.example.employmentProject.repository.JobPostingRepository;
import com.example.employmentProject.service.base.JobPostingService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SimpleJobPostingService implements JobPostingService {

    private final JobPostingRepository jobPostingRepository;
    private final CompanyRepository companyRepository;
    private final JobPostingMapper jobPostingMapper;

    public SimpleJobPostingService(JobPostingRepository jobPostingRepository, CompanyRepository companyRepository, JobPostingMapper jobPostingMapper) {
        this.jobPostingRepository = jobPostingRepository;
        this.companyRepository = companyRepository;
        this.jobPostingMapper = jobPostingMapper;
    }


    @Override
    public JobPostingDTO create(JobPostingDTO dto) {
        JobPosting entity = new JobPosting();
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

        JobPosting saved = jobPostingRepository.save(entity);
        return jobPostingMapper.toDTO(saved);
    }
    @Override
    public JobPostingDTO update(UUID id, JobPostingDTO dto) {
        JobPosting job = jobPostingRepository.findById(id)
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

        JobPosting updated = jobPostingRepository.save(job);
        return jobPostingMapper.toDTO(updated);
    }

    @Override
    public void delete(UUID id) {
        if (!jobPostingRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Silinecek ilan bulunamadı: " + id);
        }
        jobPostingRepository.deleteById(id);
    }

    @Override
    public JobPostingDTO getById(UUID id) {
        return jobPostingRepository.findById(id)
                .map(jobPostingMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "İlan bulunamadı: " + id));
    }

    @Override
    public List<JobPostingDTO> getAll() {
        List<JobPosting> jobPostingList = jobPostingRepository.findAll();
        return jobPostingMapper.toDTOList(jobPostingList);
    }

    @Override
    public List<JobPostingDTO> findByCity(String city) {
        List<JobPosting> jobPostingList = jobPostingRepository.findByLocationContainingIgnoreCase(city);
        return jobPostingMapper.toDTOList(jobPostingList);
    }

    @Override
    public List<JobPostingDTO> findByExperienceRequiredGreaterThanEqual(int years) {
        List<JobPosting> jobPostingList =jobPostingRepository.findByMinExperienceYearsLessThanEqual(years);
        return jobPostingMapper.toDTOList(jobPostingList);
    }

    @Override
    public List<JobPostingDTO> findByCompany(UUID companyId) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Şirket bulunamadı: " + companyId));
        return jobPostingMapper.toDTOList(jobPostingRepository.findByCompany(company));
    }

}
