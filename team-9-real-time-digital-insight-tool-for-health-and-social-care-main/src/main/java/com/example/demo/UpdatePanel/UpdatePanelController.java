package com.example.demo.UpdatePanel;

import com.example.demo.Search.Placement;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/myplacements") //mapping requests starts with /myplacements
public class UpdatePanelController {

    private final UpdatePanelService updatePanelService;

    public UpdatePanelController(UpdatePanelService updatePanelService) {
        this.updatePanelService = updatePanelService;
    }

    @GetMapping
    public String getMyPlacements(Model model) {
        String hardcodedUser = "user1"; //for now its hardcoded user, will change it when login system will work
        List<Placement> placements = updatePanelService.getPlacementsByUser(hardcodedUser);
        model.addAttribute("placements", placements);
        return "panel";
    }

    @GetMapping("/edit")
    public String editPlacement(@RequestParam Long placementId, Model model) {
        Placement placement = updatePanelService.getPlacementById(placementId);
        List<String> selectedTypes = List.of(placement.getPlacementType().split(",\\s*"));
        model.addAttribute("placement", placement);
        model.addAttribute("selectedTypes", selectedTypes);
        return "edit";
    }

    @PostMapping("/update")
    public String updatePlacement(
            @Valid Placement placement,
            BindingResult bindingResult,
            @RequestParam("placementType") List<String> placementType,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("placement", placement);
            return "edit"; //return to form with errors
        }

        // Join the selected types into a single comma-separated string
        String joinedTypes = String.join(", ", placementType);
        placement.setPlacementType(joinedTypes);

        // for now, its always submitted by user1 (hardcoded)
        placement.setSubmittedBy("user1");

        //update records
        updatePanelService.updatePlacement(placement);
        model.addAttribute("successMessage", "Placement updated successfully!");

        return "redirect:/myplacements?success";
    }

}
