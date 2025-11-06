package com.example.employmentProject.repository;

import com.example.employmentProject.base.BaseRepository;
import com.example.employmentProject.entity.Company;
import com.example.employmentProject.entity.JobPosition;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JobPositionRepository extends BaseRepository<JobPosition, UUID> {

    List<JobPosition> findByCompany(Company company);

    List<JobPosition> findByMinimumExperienceYearsLessThanEqual(Integer years);

    List<JobPosition> findByLocationContainingIgnoreCase(String location);

    List<JobPosition> findByTitleContainingIgnoreCase(String keyword);

    @Query(value = "SELECT * FROM job_postings j WHERE j.salary_range LIKE CONCAT('%', :range, '%')", nativeQuery = true)
    List<JobPosition> findBySalaryRange(String range);

}
