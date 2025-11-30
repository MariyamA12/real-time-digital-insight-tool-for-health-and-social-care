package com.example.demo;

import com.example.demo.accommodation.Accommodation;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AccommodationNameValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        // Initialize
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testValidVacancyName() {
        // Create accommodation with a valid name
        Accommodation accommodation = new Accommodation();
        accommodation.setVacancyName("Valid Name");

        //Validate the vacancyName field
        Set<ConstraintViolation<Accommodation>> violations = validator.validateProperty(accommodation, "vacancyName");

        assertTrue(violations.isEmpty(), "Expected no violations for a valid name");
    }

    @Test
    void testVacancyNameTooShort() {
        //Create accommodation with a short name
        Accommodation accommodation = new Accommodation();
        accommodation.setVacancyName("Abc"); // Too short

        //Validate the vacancyName field
        Set<ConstraintViolation<Accommodation>> violations = validator.validateProperty(accommodation, "vacancyName");

        //Expect one violation with the correct message
        assertEquals(1, violations.size(), "Expected one violation for a short name");
        assertEquals("Facility name must be between 5 and 50 characters",
                violations.iterator().next().getMessage());
    }

    @Test
    void testVacancyNameTooLong() {
        //Create accommodation with a long name
        Accommodation accommodation = new Accommodation();
        accommodation.setVacancyName("A".repeat(60));

        Set<ConstraintViolation<Accommodation>> violations = validator.validateProperty(accommodation, "vacancyName");

        assertEquals(1, violations.size(), "Expected one violation for a long name");
        assertEquals("Facility name must be between 5 and 50 characters",
                violations.iterator().next().getMessage());
    }

    @Test
    void testVacancyNameEmpty() {
        //Create accommodation with an empty name
        Accommodation accommodation = new Accommodation();
        accommodation.setVacancyName(""); // Empty name

        Set<ConstraintViolation<Accommodation>> violations = validator.validateProperty(accommodation, "vacancyName");

        assertEquals(1, violations.size(), "Expected one violation for an empty name");
        assertEquals("Facility name must be between 5 and 50 characters",
                violations.iterator().next().getMessage());
    }
}
