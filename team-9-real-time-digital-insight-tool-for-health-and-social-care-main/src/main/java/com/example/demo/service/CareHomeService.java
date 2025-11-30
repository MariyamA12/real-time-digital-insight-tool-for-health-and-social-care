package com.example.demo.service;

import com.example.demo.model.CareHome;
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.demo.model.Facility;
import com.example.demo.repository.CareHomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Service
public class CareHomeService {

    private final CareHomeRepository careHomeRepository;

    public CareHomeService(CareHomeRepository careHomeRepository) {
        this.careHomeRepository = careHomeRepository;
    }

    public List<CareHome> getAllCareHomes() {
        return careHomeRepository.findAll();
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

    /*public List<CareHome> getCareHomes() {
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<List<CareHome>> typeReference = new TypeReference<>() {};
        InputStream inputStream = getClass().getResourceAsStream("/data/carehomes.json");

        try {
            // Load the JSON file and to map it
            return mapper.readValue(inputStream, typeReference);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load care home data from JSON file", e);
        }
    }*/
}
