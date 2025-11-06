package com.example.employmentProject.web.rest;

import com.example.employmentProject.enums.MilitaryStatus;
import com.example.employmentProject.model.CandidateDTO;
import com.example.employmentProject.service.base.CandidateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/candidate")
public class SimpleCandidateController {

    private final CandidateService candidateService;

    public SimpleCandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public CandidateDTO create(@RequestBody CandidateDTO dto) {
        return candidateService.create(dto);
    }

    @PutMapping("/{id}")
    public CandidateDTO update(@PathVariable UUID id, @RequestBody CandidateDTO dto) {
        return candidateService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        candidateService.delete(id);
    }

    @GetMapping("/{id}")
    public CandidateDTO getById(@PathVariable UUID id) {
        return candidateService.getById(id);
    }

    @GetMapping
    public List<CandidateDTO> getAll() {
        return candidateService.getAll();
    }

    @GetMapping("/experience")
    public List<CandidateDTO> findByExperienceGreaterThanEqual(@RequestParam int years) {
        return candidateService.findByExperienceGreaterThanEqual(years);
    }

    @GetMapping("/military")
    public List<CandidateDTO> findByMilitaryService(@RequestParam MilitaryStatus militaryStatus) {
        return candidateService.findByMilitaryService(militaryStatus);
    }



}
