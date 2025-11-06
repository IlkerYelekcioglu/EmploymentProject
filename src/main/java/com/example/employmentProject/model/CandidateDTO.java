package com.example.employmentProject.model;

import com.example.employmentProject.base.BaseDTO;
import com.example.employmentProject.entity.JobPosition;
import com.example.employmentProject.enums.MilitaryStatus;

import java.util.Set;
import java.util.UUID;

public class CandidateDTO extends BaseDTO {

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Integer experienceYears;

    private MilitaryStatus militaryStatus;

    private String resumePath;

    private UUID companyId;

    private Set<String> roleNames;

    private UUID appliedPositionId;


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public MilitaryStatus getMilitaryStatus() {
        return militaryStatus;
    }

    public void setMilitaryStatus(MilitaryStatus militaryStatus) {
        this.militaryStatus = militaryStatus;
    }

    public String getResumePath() {
        return resumePath;
    }

    public void setResumePath(String resumePath) {
        this.resumePath = resumePath;
    }

    public UUID getCompanyId() {
        return companyId;
    }

    public void setCompanyId(UUID companyId) {
        this.companyId = companyId;
    }

    public Set<String> getRoleNames() {
        return roleNames;
    }

    public void setRoleNames(Set<String> roleNames) {
        this.roleNames = roleNames;
    }

    public UUID getAppliedPositionId() {
        return appliedPositionId;
    }

    public void setAppliedPositionId(UUID appliedPositionId) {
        this.appliedPositionId = appliedPositionId;
    }
}


