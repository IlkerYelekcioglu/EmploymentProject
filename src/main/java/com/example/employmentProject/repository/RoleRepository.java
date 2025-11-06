package com.example.employmentProject.repository;

import com.example.employmentProject.base.BaseRepository;
import com.example.employmentProject.entity.Role;
import com.example.employmentProject.enums.RoleName;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoleRepository extends BaseRepository<Role, UUID> {

    List<Role> findByName(RoleName name);

    List<Role> findByNameIn(List<RoleName> names);

    @Query("SELECT r FROM Role r WHERE LOWER(CAST(r.name AS string)) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Role> findByNameStringContainingIgnoreCase(@Param("name") String name);

}
