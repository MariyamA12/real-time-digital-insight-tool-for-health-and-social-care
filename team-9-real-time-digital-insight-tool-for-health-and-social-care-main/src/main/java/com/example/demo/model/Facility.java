package com.example.demo.model;

// Facility.java
public class Facility {
    private int id;
    private int placementID;
    private String facilityName;

    public Facility(int id, int placementID, String facilityName) {
        this.id = id;
        this.placementID = placementID;
        this.facilityName = facilityName;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getPlacementID() {
        return placementID;
    }

    public String getFacilityName() {
        return facilityName;
    }
}
