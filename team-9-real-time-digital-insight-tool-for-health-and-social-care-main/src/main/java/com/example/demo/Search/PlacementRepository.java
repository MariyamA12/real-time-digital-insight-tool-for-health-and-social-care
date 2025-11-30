package com.example.demo.Search;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PlacementRepository {

    private final JdbcTemplate jdbcTemplate;

    public PlacementRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Placement> findByFilters(String name, String city, String type, Integer minCapacity, Integer maxCapacity) {
        StringBuilder sql = new StringBuilder("SELECT * FROM placement WHERE 1=1");

        List<Object> params = new ArrayList<>();

        if (name != null && name.length() >= 3) { //minimum 3 letters condition
            sql.append(" AND LOWER(placementName) LIKE LOWER(?)");
            params.add("%" + name + "%");
        }
        if (city != null && !city.isEmpty()) { //checks that the city parameter is not empty.
            sql.append(" AND LOWER(placementLocation) = LOWER(?)");//adds a condition to the SQL query
            params.add(city); //adds the city parameter to the list of SQL parameters
        }
        if (type != null && !type.isEmpty()) {
            sql.append(" AND LOWER(placementType) LIKE LOWER(?)");
            params.add("%" + type + "%");
        }
        if (minCapacity != null) {
            sql.append(" AND placementCapacity >= ?");
            params.add(minCapacity);
        }
        if (maxCapacity != null) {
            sql.append(" AND placementCapacity <= ?");
            params.add(maxCapacity);
        }

        return jdbcTemplate.query(sql.toString(), params.toArray(), new PlacementRowMapper());
    }

    //find placements by location
    public List<Placement> findByPlacementLocation(String city) {
        String sql = "SELECT * FROM placement WHERE LOWER(placementLocation) = LOWER(?)"; //sql to check if string in placementLocation is equal to the value in parameter
        return jdbcTemplate.query(sql, new Object[]{city}, new PlacementRowMapper());
    }
    //find placements by both name and location
    public List<Placement> findByPlacementNameAndCity(String name, String city) {
        String sql = "SELECT * FROM placement WHERE LOWER(placementName) LIKE LOWER(?) AND LOWER(placementLocation) = LOWER(?)";
        String searchQuery = "%" + name + "%"; //results that contain the specified string
        return jdbcTemplate.query(sql, new Object[]{searchQuery, city}, new PlacementRowMapper());
    }

    // find placements by type only
    public List<Placement> findByPlacementType(String type) {
        String sql = "SELECT * FROM placement WHERE LOWER(PlacementType) LIKE LOWER(?)";
        String searchQuery = "%" + type + "%";
        return jdbcTemplate.query(sql, new Object[]{searchQuery}, new PlacementRowMapper());
    }

    // find placements by type and city
    public List<Placement> findByPlacementTypeAndCity(String type, String city) {
        String sql = "SELECT * FROM placement WHERE LOWER(PlacementType) LIKE LOWER(?) AND LOWER(PlacementLocation) = LOWER(?)";
        String searchQuery = "%" + type + "%";
        return jdbcTemplate.query(sql, new Object[]{searchQuery, city}, new PlacementRowMapper());
    }
    // find placements by type and name
    public List<Placement> findByPlacementNameAndType(String name, String type) {
        String sql = "SELECT * FROM placement WHERE LOWER(PlacementName) LIKE LOWER(?) AND LOWER(PlacementType) LIKE LOWER(?)";
        String nameSearchQuery = "%" + name + "%"; // Partial matching for name
        String typeSearchQuery = "%" + type + "%";
        return jdbcTemplate.query(sql, new Object[]{nameSearchQuery, typeSearchQuery}, new PlacementRowMapper());
    }

    // find placement by type, city, and name
    public List<Placement> findByPlacementNameAndTypeAndCity(String name, String type, String city) {
        String sql = "SELECT * FROM placement WHERE LOWER(PlacementName) LIKE LOWER(?) AND LOWER(PlacementType) LIKE LOWER(?) AND LOWER(PlacementLocation) = LOWER(?)";
        String nameSearchQuery = "%" + name + "%"; // For partial name matching
        String typeSearchQuery = "%" + type + "%";
        return jdbcTemplate.query(sql, new Object[]{nameSearchQuery, typeSearchQuery, city}, new PlacementRowMapper());
    }


    // Find all placements
    public List<Placement> findAll() {
        String sql = "SELECT * FROM placement";
        return jdbcTemplate.query(sql, new PlacementRowMapper());
    }
}
