package com.example.demo.UpdatePanel;

import com.example.demo.Search.Placement;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UpdatePanelService {
//dependency injection
    private final UpdatePanelRepository updatePanelRepository;

    public UpdatePanelService(UpdatePanelRepository updatePanelRepository) {
        this.updatePanelRepository = updatePanelRepository;
    }
//method retrieves placements submitted by logged user
    public List<Placement> getPlacementsByUser(String user) {
        return updatePanelRepository.findBySubmittedBy(user);
    }
//method retrievies placement by its ID
    public Placement getPlacementById(Long placementId) {
        return updatePanelRepository.findById(placementId);
    }
//method updates records about placement in DB
    public void updatePlacement(Placement placement) {
        updatePanelRepository.updatePlacement(placement);
    }
}
