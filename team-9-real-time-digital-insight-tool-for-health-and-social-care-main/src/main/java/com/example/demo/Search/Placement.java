package com.example.demo.Search;

import jakarta.validation.constraints.*;
public class Placement {

    private int placementID;
    @NotBlank(message = "Placement name is required.")
    @Size(min = 3, max = 100, message = "Placement name must be between 3 and 100 characters.")
    private String placementName;
    @NotEmpty(message = "Vacancy location is required")
    @Pattern(
            regexp = "Cardiff|Swansea|Newport|Wrexham|Bangor|St Asaph|St Davids",
            message = "Invalid location selected"
    )
    private String placementLocation;
    @NotNull(message = "Capacity is required.")
    @Min(value = 1, message = "Capacity must be at least 1.")
    @Max(value = 1000, message = "Capacity cannot exceed 1000.")
    private Integer placementCapacity;
    @NotEmpty(message = "Vacancy type is required")
    private String placementType;
    private String placementPhone;
    private String placementAddress;
    private String placementPostcode;
    private String submittedBy;




    // Getters and setters

    public int getPlacementID() { return placementID;}

    public void setPlacementID(int placementID) {
        this.placementID = placementID;
    }

    public String getPlacementName() {
        return placementName;
    }

    public void setPlacementName(String placementName) {
        this.placementName = placementName;
    }

    public String getPlacementLocation() {
        return placementLocation;
    }

    public void setPlacementLocation(String placementLocation) {
        this.placementLocation = placementLocation;
    }

    public Integer getPlacementCapacity() {
        return placementCapacity;
    }

    public void setPlacementCapacity(Integer placementCapacity) {
        this.placementCapacity = placementCapacity;
    }

    public String getPlacementType() { return placementType;}

    public void setPlacementType(String placementType) {this.placementType = placementType;}
    public String getPlacementPhone () {return placementPhone;}
    public void setPlacementPhone(String placementPhone) { this.placementPhone = placementPhone;}
    public String getPlacementAddress () {return placementAddress;}
    public void setPlacementAddress(String placementAddress) { this.placementAddress = placementAddress;}
    public String getPlacementPostcode () {return placementPostcode;}
    public void setPlacementPostcode(String placementPostcode) { this.placementPostcode = placementPostcode;}

    public String getSubmittedBy() {
        return submittedBy;
    }

    public void setSubmittedBy(String submittedBy) {
        this.submittedBy = submittedBy;
    }

}
