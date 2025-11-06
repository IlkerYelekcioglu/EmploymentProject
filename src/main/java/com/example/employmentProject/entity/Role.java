package com.example.employmentProject.entity;

import com.example.employmentProject.base.BaseEntity;
import com.example.employmentProject.enums.RoleName;
import jakarta.persistence.*;

@Entity
@Table(name = "ROLE")
public class Role extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "ROLE_NAME",nullable = false)
    private RoleName name;

    public Role() {
    }

    public Role(RoleName name) {
        this.name = name;
    }

    public RoleName getName() {
        return name;
    }

    public void setName(RoleName name) {
        this.name = name;
    }
}
