package com.example.employmentProject.repository;

import com.example.employmentProject.base.BaseRepository;
import com.example.employmentProject.entity.Role;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoleRepository extends BaseRepository<Role, UUID> {

    Optional<Role> findByName(String name);

    boolean existsByName(String name);

    List<Role> findByNameContainingIgnoreCase(String keyword);

}
