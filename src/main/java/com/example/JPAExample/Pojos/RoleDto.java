package com.example.JPAExample.Pojos;

import java.util.ArrayList;
import java.util.List;

public class RoleDto {
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RoleDto> getChildList() {
        return childList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setChildList(List<RoleDto> childList) {
        this.childList = childList;
    }

    private String name;

    private List<RoleDto> childList = new ArrayList<>();
    private Long id;



}
