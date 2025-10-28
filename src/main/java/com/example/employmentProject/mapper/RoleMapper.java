package com.example.employmentProject.mapper;

import com.example.employmentProject.entity.Role;
import com.example.employmentProject.model.RoleDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleMapper {

    Role toEntity (RoleDTO roleDTO);

    RoleDTO toDTO (Role role);

    List<RoleDTO> toDTOList (List<Role> roleList);

    List<Role>  toEntityList (List<RoleDTO> roleDTOList);

}
