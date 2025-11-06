package com.example.employmentProject.web.rest;

import com.example.employmentProject.enums.RoleName;
import com.example.employmentProject.model.RoleDTO;
import com.example.employmentProject.service.base.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/role")
public class SimpleRoleController {

    private final RoleService roleService;

    public SimpleRoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public RoleDTO createRole(@RequestBody RoleDTO roleDTO) {
        return roleService.create(roleDTO);
    }

    @PutMapping("/{id}")
    public RoleDTO updateRole(@PathVariable UUID id, @RequestBody RoleDTO roleDTO) {
        return roleService.update(id, roleDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable UUID id) {
        roleService.delete(id);
    }

    @GetMapping("/{id}")
    public RoleDTO getRole(@PathVariable UUID id) {
        return roleService.getRoleById(id);
    }

    @GetMapping
    public List<RoleDTO> getAll() {
        return roleService.getAll();
    }


    @GetMapping("/name/{roleName}")
    public List<RoleDTO> getRolesByName(@PathVariable RoleName roleName) {
        return roleService.findByRoleName(roleName);
    }

    @GetMapping("/names")
    public List<RoleDTO> getRolesByNames(@RequestParam List<RoleName> roleNames) {
        return roleService.findByRoleNames(roleNames);
    }
    @GetMapping("/search")
    public List<RoleDTO> findByNameContaining(@RequestParam String keyword) {
        return roleService.findByNameContaining(keyword);
    }

    @GetMapping("/all")
    public List<RoleDTO> getAllRoles() {
        return roleService.getAll();
    }
}