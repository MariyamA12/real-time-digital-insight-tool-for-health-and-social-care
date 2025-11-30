package com.example.demo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AccommodationRepository {

    private final JdbcTemplate jdbcTemplate;

    public AccommodationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean existsByName(String vacancyName) {
        String sql = "SELECT COUNT(*) FROM placement WHERE PlacementName = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, vacancyName);
        return count != null && count > 0;
    }

    //Save accommodation data submitted through form to the database
    public Long save(String name, String location, int capacity, String type, String phone, String email, String address, String postcode) {
        String sql = "INSERT INTO placement (PlacementName, PlacementLocation, PlacementCapacity, PlacementType, PlacementPhone, PlacementEmail, PlacementAddress, PlacementPostcode) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, name, location, capacity, type, phone, email, address, postcode);
        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }
    public void saveFacility(Long placementID, String facilityName) {
        String sql = "INSERT INTO facility (placementID, facilityName) VALUES (?, ?)";
        jdbcTemplate.update(sql, placementID, facilityName);
    }
}