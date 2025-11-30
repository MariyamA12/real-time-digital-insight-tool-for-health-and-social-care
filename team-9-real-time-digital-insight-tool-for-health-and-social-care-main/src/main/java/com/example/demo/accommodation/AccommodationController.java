package com.example.demo.accommodation;

import com.example.demo.repository.AccommodationRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;

@Controller
public class AccommodationController {

    private final AccommodationRepository accommodationRepository;

    public AccommodationController(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    @GetMapping("/accommodation")
    public String showForm(Model model) {
        model.addAttribute("accommodation", new Accommodation());
        model.addAttribute("allFacilities", Arrays.asList("24/7 Support", "Private Rooms", "Wheelchair Access", "Pet Friendly" , "Stair lifts", "Fall detection alarms"));
        return "accomForm";
    }

    @PostMapping("/accommodation")
    public String submitForm(
            @Valid Accommodation accommodation,
            BindingResult bindingResult,
            @RequestParam(value = "vacancyCapacity", required = false) String vacancyCapacityInput,
            Model model) {

        String errorMessage = null;
        int vacancyCapacity = 0;

        //Capacity validation
        if (vacancyCapacityInput == null || vacancyCapacityInput.trim().isEmpty()) {
            errorMessage = "Capacity is required and must be greater than 0.";
        } else {
            try {
                vacancyCapacity = Integer.parseInt(vacancyCapacityInput.trim());
                if (vacancyCapacity <= 0) {
                    errorMessage = "Capacity must be greater than 0.";
                } else if (vacancyCapacity > 1000) {
                    errorMessage = "Capacity cannot exceed 1000.";
                }
            } catch (NumberFormatException e) {
                errorMessage = "Capacity must be a valid number between 1 and 1000.";
            }
        }
        //checkbox validation min 1 checkbox must be checked
        if (accommodation.getFacilities() == null || accommodation.getFacilities().isEmpty()) {
            bindingResult.rejectValue("facilities", "error.facilities", "At least one facility must be selected.");
        }

        //Form validation check
        if (bindingResult.hasErrors() || errorMessage != null) {
            model.addAttribute("accommodation", accommodation);
            model.addAttribute("errorMessage", errorMessage);
            model.addAttribute("allFacilities", Arrays.asList("24/7 Support", "Private Rooms", "Wheelchair Access", "Pet Friendly", "Stair lifts", "Fall detection alarms"));
            return "accomForm"; // Powrót do formularza
        }

        //Check for duplicate name
        if (accommodationRepository.existsByName(accommodation.getVacancyName())) {
            bindingResult.rejectValue("vacancyName", "error.vacancyName", "A placement with this name already exists.");
            model.addAttribute("accommodation", accommodation);
            model.addAttribute("allFacilities", Arrays.asList("24/7 Support", "Private Rooms", "Wheelchair Access", "Pet Friendly", "Stair lifts", "Fall detection alarms"));
            return "accomForm"; // Powrót do formularza
        }

        //Save to accommodation
        String vacancyTypeString = String.join(", ", accommodation.getVacancyType());
        Long placementID = accommodationRepository.save(
                accommodation.getVacancyName(),
                accommodation.getVacancyLocation(),
                vacancyCapacity,
                vacancyTypeString,
                accommodation.getVacancyPhone(),
                accommodation.getVacancyEmail(),
                accommodation.getVacancyAddress(),
                accommodation.getVacancyPostcode()
        );

        //Save facilities
        if (accommodation.getFacilities() != null && !accommodation.getFacilities().isEmpty()) {
            for (String facility : accommodation.getFacilities()) {
                accommodationRepository.saveFacility(placementID, facility);
            }
        }

        //Success Message
        model.addAttribute("successMessage", "Accommodation submitted successfully!");
        model.addAttribute("allFacilities", Arrays.asList("24/7 Support", "Private Rooms", "Wheelchair Access", "Pet Friendly" , "Stair lifts", "Fall detection alarms"));

        return "accomForm"; // Powrót do formularza z sukcesem
    }
    }