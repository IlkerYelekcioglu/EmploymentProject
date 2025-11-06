package com.example.employmentProject.service.base;

import com.example.employmentProject.enums.RoleName;
import com.example.employmentProject.model.RoleDTO;

import java.util.List;
import java.util.UUID;

public interface RoleService {

    RoleDTO create(RoleDTO dto);

    RoleDTO update(UUID id, RoleDTO dto);

    void delete(UUID id);

    RoleDTO getRoleById(UUID id);

    List<RoleDTO> getAll();

    List<RoleDTO> findByRoleName(RoleName name);

    List<RoleDTO> findByRoleNames(List<RoleName> names);

    List<RoleDTO> findByNameContaining(String keyword);
}
