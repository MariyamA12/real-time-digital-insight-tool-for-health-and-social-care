package com.example.demo.repository;

import com.example.demo.model.CareHome;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public class CareHomeRepository {

    private final JdbcTemplate jdbcTemplate;

    public CareHomeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CareHome> findAll() {
        String sql = "SELECT * FROM placement"; // Selecting the local table
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(CareHome.class));
    }
}