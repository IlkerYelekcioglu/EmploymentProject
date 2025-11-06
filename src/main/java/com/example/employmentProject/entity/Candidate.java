package com.example.employmentProject.entity;


import com.example.employmentProject.base.BaseEntity;
import com.example.employmentProject.enums.MilitaryStatus;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "CANDIDATE")
public class Candidate extends BaseEntity {

    @Column(name = "FIRST_NAME",nullable = false)
    private String firstName;

    @Column(name = "LAST_NAME",nullable = false)
    private String lastName;

    @Column(name = "EMAIL",nullable = false,unique = true)
    private String email;

    @Column(name = "PHONE")
    private String phone;

    @Column(name="PASSWORD_HASH",nullable = false)
    private String passwordHash;

    @Column(name = "EXPERIENCE_YEARS")
    private Integer experienceYears;

    @Enumerated(EnumType.STRING)
    @Column(name = "MILITARY_STATUS")
    private MilitaryStatus militaryStatus;

    @Column(name = "RESUME_PATH")
    private String resumePath;


    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "CANDIDATE_ROLE",
            joinColumns = @JoinColumn(name = "CANDIDATE_ID"),
            inverseJoinColumns = @JoinColumn(name = "ROLE_ID")
    )
    private Set<Role> roles = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "COMPANY_ID")
    private Company company;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APPLIED_POSITION_ID")
    private JobPosition appliedPosition;


    public Candidate(String firstName, String lastName, String email, String phone, String passwordHash, Integer experienceYears, MilitaryStatus militaryStatus, String resumePath, Set<Role> roles, Company company,JobPosition appliedPosition) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
        this.experienceYears = experienceYears;
        this.militaryStatus = militaryStatus;
        this.resumePath = resumePath;
        this.roles = roles;
        this.company = company;
        this.appliedPosition = appliedPosition;
    }

    public Candidate() {
    }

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

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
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

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public JobPosition getAppliedPosition() {
        return appliedPosition;
    }

    public void setAppliedPosition(JobPosition appliedPosition) {
        this.appliedPosition = appliedPosition;
    }
}
