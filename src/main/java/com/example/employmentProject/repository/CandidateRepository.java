package com.example.employmentProject.repository;

import com.example.employmentProject.base.BaseRepository;
import com.example.employmentProject.entity.Candidate;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public interface CandidateRepository extends BaseRepository<Candidate, UUID> {

    Candidate findByEmail(String email);

    List<Candidate> findByCompanyId(UUID companyId);

    List<Candidate> findByExperienceYearsGreaterThanEqual(Integer years);

    List<Candidate> findByMilitaryStatus(boolean  done);

    @Query(value = """
    SELECT * 
    FROM candidate c
    INNER JOIN candidate_role cr ON c.id = cr.candidate_id
    INNER JOIN role r ON r.id = cr.role_id
    WHERE r.name IN :roles
    """, nativeQuery = true)
    List<Candidate> findByRoleNames(@Param("roles") Set<String> roles);

    List<Candidate> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);


}
