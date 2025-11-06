package com.example.employmentProject.service;

import com.example.employmentProject.entity.Candidate;
import com.example.employmentProject.enums.MilitaryStatus;
import com.example.employmentProject.mapper.CandidateMapper;
import com.example.employmentProject.model.CandidateDTO;
import com.example.employmentProject.repository.CandidateRepository;
import com.example.employmentProject.service.base.CandidateService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SimpleCandidateService implements CandidateService {

    private final CandidateRepository candidateRepository;
    private final CandidateMapper candidateMapper;

    public SimpleCandidateService(CandidateRepository candidateRepository, CandidateMapper candidateMapper) {
        this.candidateRepository = candidateRepository;
        this.candidateMapper = candidateMapper;
    }

    @Override
    public CandidateDTO create(CandidateDTO dto) {
        Candidate entity = new Candidate();
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setExperienceYears(dto.getExperienceYears());
        entity.setMilitaryStatus(dto.getMilitaryStatus());

        Candidate saved = candidateRepository.save(entity);
        return candidateMapper.toDTO(saved);
    }
    @Override
    public CandidateDTO update(UUID id, CandidateDTO dto) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Aday bulunamadı: " + id));

        candidate.setFirstName(dto.getFirstName());
        candidate.setLastName(dto.getLastName());
        candidate.setEmail(dto.getEmail());
        candidate.setPhone(dto.getPhone());
        candidate.setExperienceYears(dto.getExperienceYears());
        candidate.setMilitaryStatus(dto.getMilitaryStatus());

        Candidate updated = candidateRepository.save(candidate);
        return candidateMapper.toDTO(updated);
    }
    @Override
    public void delete(UUID id) {
        if (!candidateRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Aday bulunamadı: " + id);
        }
        candidateRepository.deleteById(id);
    }

    @Override
    public CandidateDTO getById(UUID id) {
        return candidateRepository.findById(id)
                .map(candidateMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Aday bulunamadı: " + id));
    }
    @Override
    public List<CandidateDTO> getAll() {
        List<Candidate> candidates = candidateRepository.findAll();
        return candidateMapper.toDTOList(candidates);
    }
    @Override
    public List<CandidateDTO> findByExperienceGreaterThanEqual(int years) {
        List<Candidate> candidates = candidateRepository.findByExperienceYearsGreaterThanEqual(years);
        return candidateMapper.toDTOList(candidates);
    }

    @Override
    public List<CandidateDTO> findByMilitaryService(MilitaryStatus militaryStatus) {
        List<Candidate> candidateList = candidateRepository.findByMilitaryStatus(militaryStatus);
        return candidateMapper.toDTOList(candidateList);
    }


}
