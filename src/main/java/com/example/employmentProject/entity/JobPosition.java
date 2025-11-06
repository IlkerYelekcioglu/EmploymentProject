package com.example.employmentProject.entity;

import com.example.employmentProject.base.BaseEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "JOB_POSITION")
public class JobPosition extends BaseEntity {

    @Column(name = "TITLE",nullable = false)
    private String title;

    @Column(name = "DESCRIPTION",length = 4000)
    private String description;

    @Column(name = "MINIMUM_EXPERIENCE_YEARS")
    private Integer minimumExperienceYears;

    @Column(name = "LOCATION")
    private String location;

    @Column(name = "SALARY_RANGE")
    private String salaryRange;


    @ManyToOne
    @JoinColumn(name = "COMPANY_ID")
    private Company company;

    @OneToMany(mappedBy = "appliedPosition", cascade = CascadeType.ALL)
    private List<Candidate> applicants = new ArrayList<>();

    public JobPosition() {
    }

    public JobPosition(String title, String description, Integer minimumExperienceYears, String location, String salaryRange, Company company, List<Candidate> applicants) {
        this.title = title;
        this.description = description;
        this.minimumExperienceYears = minimumExperienceYears;
        this.location = location;
        this.salaryRange = salaryRange;
        this.company = company;
        this.applicants = applicants;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMinimumExperienceYears() {
        return minimumExperienceYears;
    }

    public void setMinimumExperienceYears(Integer minimumExperienceYears) {
        this.minimumExperienceYears = minimumExperienceYears;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSalaryRange() {
        return salaryRange;
    }

    public void setSalaryRange(String salaryRange) {
        this.salaryRange = salaryRange;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public List<Candidate> getApplicants() {
        return applicants;
    }

    public void setApplicants(List<Candidate> applicants) {
        this.applicants = applicants;
    }
}
