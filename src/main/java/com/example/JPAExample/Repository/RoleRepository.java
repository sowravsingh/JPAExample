package com.example.JPAExample.Repository;



import com.example.JPAExample.Entities.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class RoleRepository {

    @Autowired
    private  JdbcTemplate jdbcTemplate;

    public List<Role> findAll() {
        return jdbcTemplate.query("SELECT * FROM role",
                (rs, rowNum) -> {
                    Role r = new Role();
                    r.setName(rs.getString("name"));
                    r.setId(rs.getLong("id"));
                    r.setParent_id(rs.getObject("parent_id") != null ? rs.getLong("parent_id") : null);
                    r.setColor(rs.getString("color"));
                    return r;
                });
    }





}
