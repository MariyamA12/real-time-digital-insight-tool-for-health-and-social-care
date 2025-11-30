package com.example.demo.Search;

import com.example.demo.model.Facility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Service
public class PlacementService {

    private final PlacementRepository placementRepository;

    public PlacementService(PlacementRepository placementRepository) {
        this.placementRepository = placementRepository;
    }

    public List<Placement> findByFilters(String name, String city, String type, Integer minCapacity, Integer maxCapacity) {
        return placementRepository.findByFilters(name, city, type, minCapacity, maxCapacity);
    }

    public List<Placement> getAllPlacements() {
        return placementRepository.findAll();
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //SQL selecting all records from facility table which have a specific placementID
    public List<Facility> getFacilitiesByPlacementID(int placementID) {
        String sql = "SELECT * FROM facility WHERE placementID = ?";
        return jdbcTemplate.query(sql, new Object[]{placementID}, this::mapFacility);
    }

    private Facility mapFacility(ResultSet rs, int rowNum) throws SQLException {
        return new Facility(
                rs.getInt("id"),
                rs.getInt("placementID"),
                rs.getString("facilityName")
        );
    }
}
