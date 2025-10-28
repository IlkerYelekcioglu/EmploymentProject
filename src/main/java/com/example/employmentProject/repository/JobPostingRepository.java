package com.example.employmentProject.repository;

import com.example.employmentProject.base.BaseRepository;
import com.example.employmentProject.entity.Company;
import com.example.employmentProject.entity.JobPosting;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JobPostingRepository extends BaseRepository<JobPosting, UUID> {

    List<JobPosting> findByCompany(Company company);

    List<JobPosting> findByMinExperienceYearsLessThanEqual(Integer years);

    List<JobPosting> findByLocationContainingIgnoreCase(String location);

    List<JobPosting> findByTitleContainingIgnoreCase(String keyword);

    @Query(value = "SELECT * FROM job_postings j WHERE j.salary_range LIKE CONCAT('%', :range, '%')", nativeQuery = true)
    List<JobPosting> findBySalaryRange(String range);

}
