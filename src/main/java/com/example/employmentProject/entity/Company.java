package com.example.employmentProject.entity;

import com.example.employmentProject.base.BaseEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "COMPANY")
public class Company extends BaseEntity {

    @Column(name = "COMPANY_NAME")
    private String companyName;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "EMAIL")
    private String email;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobPosition> jobPostings = new ArrayList<>();

    @Column(name = "CITY")
    private String city;


    public Company() {
    }

    public Company(String companyName, String address, String phone, String email,String city) {
        this.companyName = companyName;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.city = city;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<JobPosition> getJobPostings() {
        return jobPostings;
    }

    public void setJobPostings(List<JobPosition> jobPostings) {
        this.jobPostings = jobPostings;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
