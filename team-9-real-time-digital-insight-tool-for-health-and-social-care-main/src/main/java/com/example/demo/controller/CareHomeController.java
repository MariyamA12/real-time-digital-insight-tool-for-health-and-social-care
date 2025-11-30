package com.example.demo.controller;

import com.example.demo.model.CareHome;
import com.example.demo.model.Facility;
import com.example.demo.service.CareHomeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class CareHomeController {

    private final CareHomeService careHomeService;

    public CareHomeController(CareHomeService careHomeService) {
        this.careHomeService = careHomeService;
    }

    @GetMapping("/carehomes")
    public String getCareHomes(Model model) {
        //get all placements
        List<CareHome> careHomes = careHomeService.getAllCareHomes();

        //get a list of placements with number of beds > 0
        List<CareHome> filteredCareHomes = careHomes.stream()
                .filter(careHome -> careHome.getPlacementCapacity() > 0)
                .collect(Collectors.toList());

        //mapping facilities
        Map<Integer, List<Facility>> facilitiesMap = filteredCareHomes.stream()
                .collect(Collectors.toMap(
                        CareHome::getPlacementID,
                        ch -> careHomeService.getFacilitiesByPlacementID(ch.getPlacementID())
                ));

        // add data to the model
        model.addAttribute("careHomes", filteredCareHomes);
        model.addAttribute("facilitiesMap", facilitiesMap);

        return "carehomes";
    }
}
