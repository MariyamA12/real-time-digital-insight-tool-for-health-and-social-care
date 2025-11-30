package com.example.demo;

import com.example.demo.accommodation.Accommodation;
import com.example.demo.accommodation.AccommodationController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import static org.mockito.Mockito.*;

class AccommodationControllerCapacityTest {

    private AccommodationController controller;
    private Model mockModel;
    private BindingResult mockResult;

    @BeforeEach
    void setUp() {
        mockModel = mock(Model.class); // Mock model
        mockResult = mock(BindingResult.class); // Mock binding result
        controller = new AccommodationController(null); // Pass null
    }

    @Test
    void emptyCapacity() {

        Accommodation accommodation = new Accommodation(); //  object for validation
        String capacity = ""; // Empty input
        when(mockResult.hasErrors()).thenReturn(false);
        //Call the submitForm method
        controller.submitForm(accommodation, mockResult, capacity, mockModel);
        //Verify that the correct error message is added
        verify(mockModel).addAttribute(eq("errorMessage"), eq("Capacity is required and must be greater than 0."));
    }

    @Test
    void invalidCapacity() {

        Accommodation accommodation = new Accommodation();
        String capacity = "1000000000000000"; // Invalid input that exceeds Integer range
        when(mockResult.hasErrors()).thenReturn(false);
        //Call the submitForm method
        controller.submitForm(accommodation, mockResult, capacity, mockModel);
        //Verify that the correct error message is added
        verify(mockModel).addAttribute(eq("errorMessage"), eq("Capacity must be a valid number between 1 and 1000."));
    }

    @Test
    void exceedingCapacity() {

        Accommodation accommodation = new Accommodation();
        String capacity = "1500"; // Exceeds limit
        when(mockResult.hasErrors()).thenReturn(false);
        //Call the submitForm method
        controller.submitForm(accommodation, mockResult, capacity, mockModel);
        //Verify that the correct error message is added
        verify(mockModel).addAttribute(eq("errorMessage"), eq("Capacity cannot exceed 1000."));
    }

}
