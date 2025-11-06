package com.example.employmentProject.service;

import com.example.employmentProject.entity.Role;
import com.example.employmentProject.enums.RoleName;
import com.example.employmentProject.mapper.RoleMapper;
import com.example.employmentProject.model.RoleDTO;
import com.example.employmentProject.repository.RoleRepository;
import com.example.employmentProject.service.base.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SimpleRoleService implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public SimpleRoleService(RoleRepository roleRepository, RoleMapper roleMapper) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
    }


    @Override
    public RoleDTO create(RoleDTO dto) {
        Role entity = new Role();
        entity.setName(dto.getName());

        Role saved = roleRepository.save(entity);
        return roleMapper.toDTO(saved);
    }

    @Override
    public RoleDTO update(UUID id, RoleDTO dto) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Rol bulunamadı: " + id));

        role.setName(dto.getName());

        Role updated = roleRepository.save(role);
        return roleMapper.toDTO(updated);
    }

    @Override
    public void delete(UUID id) {
        if (!roleRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Silinecek rol bulunamadı: " + id);
        }
        roleRepository.deleteById(id);
    }

    @Override
    public RoleDTO getRoleById(UUID id) {
        return roleRepository.findById(id)
                .map(roleMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Rol bulunamadı: " + id));
    }

    @Override
    public List<RoleDTO> getAll() {
        List<Role> roles = roleRepository.findAll();
        return roleMapper.toDTOList(roles);
    }

    @Override
    public List<RoleDTO> findByRoleName(RoleName name) {
        List<Role> roles = roleRepository.findByName(name);
        return roleMapper.toDTOList(roles);
    }

    @Override
    public List<RoleDTO> findByRoleNames(List<RoleName> names) {
        List<Role> roles = roleRepository.findByNameIn(names);
        return roleMapper.toDTOList(roles);
    }

    @Override
    public List<RoleDTO> findByNameContaining(String name) {
        List<Role> roles = roleRepository.findByNameStringContainingIgnoreCase(name);
        return roleMapper.toDTOList(roles);
    }
}
