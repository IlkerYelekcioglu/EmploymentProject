package com.example.employmentProject.web.rest;

import com.example.employmentProject.model.CompanyDTO;
import com.example.employmentProject.service.base.CompanyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/company")
public class SimpleCompanyController {

    private final CompanyService companyService;

    public SimpleCompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public CompanyDTO create(@RequestBody CompanyDTO companyDTO) {
        return companyService.create(companyDTO);
    }

    @GetMapping("/{id}")
    public CompanyDTO getById(@PathVariable UUID id) {
        return companyService.getById(id);
    }

    @GetMapping
    public List<CompanyDTO> getAll() {
        return companyService.getAll();
    }

    @PutMapping("/{id}")
    public CompanyDTO update(@PathVariable UUID id, @RequestBody CompanyDTO companyDTO) {
        return companyService.update(companyDTO, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        companyService.delete(id);
    }

    @GetMapping("/by-email")
    public CompanyDTO findByEmail(@RequestParam String email) {
        return companyService.findByEmail(email);
    }

    @GetMapping("/exists")
    public boolean existsByCompanyName(@RequestParam String name) {
        return companyService.existsByCompanyName(name);
    }

    @GetMapping("/search")
    public List<CompanyDTO> findByCompanyNameContaining(@RequestParam String keyword) {
        return companyService.findByCompanyNameContaining(keyword);
    }

    @GetMapping("/city")
    public List<CompanyDTO> findByCity(@RequestParam String city) {
        return companyService.findByCity(city);
    }

}
