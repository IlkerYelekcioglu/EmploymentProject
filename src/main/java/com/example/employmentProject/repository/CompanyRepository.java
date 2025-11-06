package com.example.employmentProject.repository;

import com.example.employmentProject.base.BaseRepository;
import com.example.employmentProject.entity.Company;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CompanyRepository extends BaseRepository<Company, UUID> {

    Company findByEmail(String email);

    boolean existsByCompanyName(String name);

    List<Company> findByCompanyNameContainingIgnoreCase(String keyword);

    @Query(value = "SELECT * FROM company c WHERE c.address LIKE CONCAT('%', :city, '%')", nativeQuery = true)
    List<Company> findByCity(String city);


}
