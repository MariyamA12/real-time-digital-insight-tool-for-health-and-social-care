package com.example.demo.model;

public class CareHome{
private Long placementID;
private String placementName;
private String placementLocation;
private Integer placementCapacity;
private String placementType;
private String placementPhone;
private String placementAddress;
private String placementPostcode;


// Getters and setters

public int getPlacementID() {
    return Math.toIntExact(placementID);
}

public void setPlacementID(Long placementID) {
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

public String getPlacementType() {
    return placementType;
}

public void setPlacementType(String placementType) {
    this.placementType = placementType;
}
public String getPlacementPhone () {return placementPhone;}
public void setPlacementPhone(String placementPhone) { this.placementPhone = placementPhone;}
public String getPlacementAddress () {return placementAddress;}
public void setPlacementAddress(String placementAddress) { this.placementAddress = placementAddress;}
public String getPlacementPostcode () {return placementPostcode;}
public void setPlacementPostcode(String placementPostcode) { this.placementPostcode = placementPostcode;}


}

