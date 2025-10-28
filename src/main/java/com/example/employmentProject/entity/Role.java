package com.example.employmentProject.entity;

import com.example.employmentProject.base.BaseEntity;
import com.example.employmentProject.enums.RoleName;
import jakarta.persistence.*;

@Entity
@Table(name = "Roles")
public class Role extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private RoleName name;


    public RoleName getName() {
        return name;
    }

    public void setName(RoleName name) {
        this.name = name;
    }
}
