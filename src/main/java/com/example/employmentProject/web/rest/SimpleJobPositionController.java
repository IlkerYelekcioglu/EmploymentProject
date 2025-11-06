package com.example.employmentProject.web.rest;

import com.example.employmentProject.model.JobPositionDTO;
import com.example.employmentProject.service.base.JobPositionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/jobPosition")
public class SimpleJobPositionController {

    private final JobPositionService jobPositionService;

    public SimpleJobPositionController(JobPositionService jobPositionService) {
        this.jobPositionService = jobPositionService;
    }

    @PostMapping
    public JobPositionDTO createJobPosition(@RequestBody JobPositionDTO jobPositionDTO) {
        return jobPositionService.create(jobPositionDTO);
    }

    @PutMapping("/{id}")
    public JobPositionDTO updateJobPosition(@PathVariable UUID id, @RequestBody JobPositionDTO jobPositionDTO) {
        return jobPositionService.update(id, jobPositionDTO);
    }

    @DeleteMapping("/id")
    public void deleteJobPosition(@PathVariable UUID id) {
        jobPositionService.delete(id);
    }

    @GetMapping("/{id}")
    public JobPositionDTO getJobPositionById(@PathVariable UUID id){
        return jobPositionService.getById(id);
    }

    @GetMapping
    public List<JobPositionDTO> getJobPositions(){
        return jobPositionService.getAll();
    }

    @GetMapping("/company/{companyId}")
    public List<JobPositionDTO> getJobPositionsByCompany(@PathVariable UUID companyId){
        return jobPositionService.findByCompany(companyId);
    }

    @GetMapping("/search")
    public List<JobPositionDTO> search(@RequestParam String keyword){
        return jobPositionService.findByTitleContaining(keyword);
    }

    @GetMapping("/city")
    public List<JobPositionDTO> findByCity(@RequestParam String city) {
        return jobPositionService.findByCity(city);
    }

    @GetMapping("/experience")
    public List<JobPositionDTO> findByMinimumExperienceYearsLessThanEqual(@RequestParam int years) {
        return jobPositionService.findByMinimumExperienceYearsLessThanEqual(years);
    }

}
