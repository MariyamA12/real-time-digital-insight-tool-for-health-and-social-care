package com.example.demo.UpdatePanel;

import com.example.demo.Search.Placement;
import com.example.demo.Search.PlacementRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UpdatePanelRepository {

    private final JdbcTemplate jdbcTemplate;

    public UpdatePanelRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    //find placements submitted by logged user. it will be changed when login system will work
    public List<Placement> findBySubmittedBy(String submittedBy) {
        String sql = "SELECT * FROM placement WHERE SubmittedBy = ?";
        return jdbcTemplate.query(sql, new Object[]{submittedBy}, new PlacementRowMapper());
    }
    //find placement based on its ID
    public Placement findById(Long placementId) {
        String sql = "SELECT * FROM placement WHERE PlacementID = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{placementId}, new PlacementRowMapper());
    }
    //method updates a placement record with new data
    public void updatePlacement(Placement placement) {
        String sql = "UPDATE placement SET PlacementName = ?, PlacementLocation = ?, PlacementCapacity = ?, PlacementType = ? WHERE PlacementID = ?";
        jdbcTemplate.update(sql,
                placement.getPlacementName(),
                placement.getPlacementLocation(),
                placement.getPlacementCapacity(),
                placement.getPlacementType(),
                placement.getPlacementID());
    }
}
