package com.example.JPAExample.controller;

import com.example.JPAExample.Pojos.RoleDto;
import com.example.JPAExample.custom_annotation.LogMethodParam;
import com.example.JPAExample.exception.InvalidJsonException;
import com.example.JPAExample.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RoleController {

    private static final Logger log = LoggerFactory.getLogger(RoleController.class);

    @Autowired
    RoleService roleService;

    @GetMapping("/getAllRoles")
    @LogMethodParam
    public ResponseEntity<List<RoleDto>> getAllRoles() {

        List<RoleDto> allRoles = roleService.getAllRoles();


        return ResponseEntity.ok(allRoles);
    }


    @GetMapping("/getRoleByID")
    @LogMethodParam
    public ResponseEntity<RoleDto> getRoleById(@RequestParam Long id) {

        if(id ==null){
            throw  new InvalidJsonException("please provide valid id");
        }

        RoleDto roleById = roleService.getRoleById(id);


        return ResponseEntity.ok(roleById);
    }
}
