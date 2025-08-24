package com.example.JPAExample.service;


import com.example.JPAExample.Entities.Role;
import com.example.JPAExample.Pojos.RoleDto;
import com.example.JPAExample.Repository.RoleRepository;
import com.example.JPAExample.custom_annotation.LogMethodParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class RoleService {

    @Autowired
    RoleRepository roleRepository;


     public List<RoleDto> getAllRoles() {


         List<RoleDto> roleDtoList = new ArrayList<>();
         List<Role> allRoles = roleRepository.findAll();

         Map<Long, List<RoleDto>> parentIdVsRole = new HashMap<>();

         for (Role role : allRoles) {
             RoleDto roleDto = new RoleDto();
             roleDto.setId(role.getId());
             roleDto.setName(role.getName());
             roleDto.setChildList(new ArrayList<>());

             if (role.getParent_id() != null && role.getParent_id() != 0) {
                 parentIdVsRole.computeIfAbsent(role.getParent_id(), k -> new ArrayList<>()).add(roleDto);
             } else {
                 roleDtoList.add(roleDto);
             }
         }


         for (RoleDto root : roleDtoList) {
             buildHierarchy(root, parentIdVsRole);
         }

         return roleDtoList;
     }


    private void buildHierarchy(RoleDto parent, Map<Long, List<RoleDto>> parentIdVsRole) {
        List<RoleDto> children = parentIdVsRole.get(parent.getId());
        if (children != null && !children.isEmpty()) {
            parent.setChildList(children);
            for (RoleDto child : children) {
                buildHierarchy(child, parentIdVsRole);
            }
        }
    }


    @LogMethodParam
    public RoleDto getRoleById(Long id) {

        List<Role> allRoles=roleRepository.findAll();

        Map<Long, List<RoleDto>> parentIdVsRole = new HashMap<>();
        RoleDto requiredRoleDto =null;

        for (Role role : allRoles) {
            RoleDto roleDto = new RoleDto();
            roleDto.setId(role.getId());
            roleDto.setName(role.getName());
            roleDto.setChildList(new ArrayList<>());

            if (role.getParent_id() != null && role.getParent_id() != 0) {
                parentIdVsRole.computeIfAbsent(role.getParent_id(), k -> new ArrayList<>()).add(roleDto);
            }
            if(role.getId() == id){
                requiredRoleDto= roleDto;
            }
        }

        if(requiredRoleDto == null || !parentIdVsRole.containsKey(requiredRoleDto.getId())){
            return  requiredRoleDto;
        }

        buildHierarchy(requiredRoleDto, parentIdVsRole);


         return requiredRoleDto;
    }


}
