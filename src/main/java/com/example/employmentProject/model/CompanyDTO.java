package com.example.employmentProject.model;

import com.example.employmentProject.base.BaseDTO;

import java.util.List;
import java.util.UUID;

public class CompanyDTO extends BaseDTO {

    private String companyName;

    private String address;

    private String phone;

    private String email;

    private List<UUID> jobPostingIds;

    private String city;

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

    public List<UUID> getJobPostingIds() {
        return jobPostingIds;
    }

    public void setJobPostingIds(List<UUID> jobPostingIds) {
        this.jobPostingIds = jobPostingIds;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
