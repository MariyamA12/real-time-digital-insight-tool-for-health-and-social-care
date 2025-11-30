package com.example.demo.Search;


import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

//implementation of rowmappers to map rows of sql result set to placement objects
public class PlacementRowMapper implements RowMapper<Placement> {

    @Override
    public Placement mapRow(ResultSet rs, int rowNum) throws SQLException {
        Placement placement = new Placement();
        //map each column
        placement.setPlacementID(rs.getInt("PlacementID"));
        placement.setPlacementName(rs.getString("PlacementName"));
        placement.setPlacementLocation(rs.getString("PlacementLocation"));
        placement.setPlacementCapacity(rs.getInt("PlacementCapacity"));
        placement.setPlacementType(rs.getString("PlacementType"));
        placement.setPlacementPhone(rs.getString("PlacementPhone"));
        placement.setPlacementAddress(rs.getString("PlacementAddress"));
        placement.setPlacementPostcode(rs.getString("PlacementPostcode"));
        placement.setSubmittedBy(rs.getString("SubmittedBy"));
        return placement;
    }
}
