package com.example.demo.controller;

import com.example.demo.model.CareHome;
import com.example.demo.service.CareHomeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ReportController {
    private final CareHomeService careHomeService;
    private List<String> nameList = new ArrayList<>();
    private List<String> locationList = new ArrayList<>();
    private List<Integer> totalBedsList = new ArrayList<>();
    private List<String> typeList = new ArrayList<>();


    public ReportController(CareHomeService careHomeService) {
        this.careHomeService = careHomeService;
    }

    @GetMapping("/report")
    public ModelAndView getReportList() {
        ModelAndView modelAndView = new ModelAndView("report");

        List<CareHome> careHomes = careHomeService.getAllCareHomes();

        for (CareHome careHome : careHomes) {
            if(!nameList.contains(careHome.getPlacementName())) {
                nameList.add(careHome.getPlacementName());
                locationList.add(careHome.getPlacementLocation());
                totalBedsList.add(careHome.getPlacementCapacity());
                typeList.add(careHome.getPlacementType());
            }
        }

        modelAndView.addObject("nameListItems", nameList);
        modelAndView.addObject("locationListItems", locationList);
        modelAndView.addObject("totalBedsListItems", totalBedsList);
        modelAndView.addObject("typeListItems", typeList);
        //modelAndView.addObject("availableBedsPercentageListItems", availableBedsPercentageList);

        return modelAndView;
    }
}
