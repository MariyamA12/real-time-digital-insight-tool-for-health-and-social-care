package com.example.demo.Search;

import com.example.demo.model.Facility;
import com.example.demo.service.CareHomeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
//mapping all requests starts with /placements
@RequestMapping("/placements")
public class PlacementController {

    private final PlacementService placementService;
    private final CareHomeService careHomeService;

    public PlacementController(PlacementService placementService, CareHomeService careHomeService) {
        this.placementService = placementService;
        this.careHomeService = careHomeService;
    }
    //mapping GET requests on /search
    @GetMapping("/search")
    public String searchPlacements(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "city", required = false) String city,
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "minCapacity", required = false) Integer minCapacity,
            @RequestParam(name = "maxCapacity", required = false) Integer maxCapacity,
            Model model) {
    //list to store search results
        List<Placement> placements;

        //check if search input has at least 3 letters
        if (name != null && !name.isEmpty() && name.length() < 3) {
            placements = List.of(); //return empty list
        } else {
            placements = placementService.findByFilters(name, city, type, minCapacity, maxCapacity);
        }
        Map<Integer, List<Facility>> facilitiesMap = new HashMap<>();
        for (Placement placement : placements) {
            facilitiesMap.put(placement.getPlacementID(),
                    careHomeService.getFacilitiesByPlacementID(placement.getPlacementID()));
        }

        //add results to model
        model.addAttribute("placements", placements);
        model.addAttribute("facilitiesMap", facilitiesMap);
        model.addAttribute("searchPerformed",
                (name != null && !name.isEmpty()) || city != null || type != null || minCapacity != null || maxCapacity != null);

        return "search/searchList";
    }
}
