package com.example.employmentProject.model;

import com.example.employmentProject.base.BaseDTO;
import com.example.employmentProject.enums.RoleName;

public class RoleDTO extends BaseDTO {

     private RoleName name;

    public RoleName getName() {
        return name;
    }

    public void setName(RoleName name) {
        this.name = name;
    }
}
