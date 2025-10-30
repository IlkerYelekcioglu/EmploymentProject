package com.example.employmentProject.entity;

import com.example.employmentProject.base.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "JOB_POSITON")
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
}
