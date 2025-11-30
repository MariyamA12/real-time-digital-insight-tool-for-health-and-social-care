package com.example.demo.accommodation;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Accommodation {

    @Size(min = 5, max = 50, message = "Facility name must be between 5 and 50 characters")
    private String vacancyName;

    @NotEmpty(message = "Location is required")
    @Pattern(
            regexp = "Cardiff|Swansea|Newport|Wrexham|Bangor|St Asaph|St Davids",
            message = "Invalid location selected"
    )
    private String vacancyLocation;

    @NotEmpty(message = "At least one care type must be selected")
    private List<String> vacancyType;


    @NotEmpty(message = "Phone number is required")
    @Pattern(
            regexp = "^(?:\\+44|0)\\d{10}$",
            message = "Invalid UK phone number format"
    )

    private String vacancyPhone;

    @NotEmpty(message = "Email is required")
    @Email(message = "Invalid email format")
    private String vacancyEmail;

    @Size(min = 5, max = 50, message = "Address must be between 5 and 50 characters")
    private String vacancyAddress;

    @NotEmpty(message = "Postcode cannot be empty")
    @Pattern(regexp = "^[A-Za-z]{1,2}\\d[A-Za-z\\d]?\\s?\\d[A-Za-z]{2}$", message = "Invalid UK postcode format")
    private String vacancyPostcode;

    private List<String> facilities;

    public Accommodation() {
        this.vacancyName = "";
        this.vacancyLocation = "";
        this.vacancyType = List.of();
        this.vacancyEmail = "";
        this.vacancyPhone = "";
        this.vacancyAddress = "";
        this.vacancyPostcode = "";
        this.facilities = new ArrayList<>();

    }
    public List<String> getFacilities() {
        return facilities;
    }

    public void setFacilities(List<String> facilities) {
        this.facilities = facilities;
    }
}