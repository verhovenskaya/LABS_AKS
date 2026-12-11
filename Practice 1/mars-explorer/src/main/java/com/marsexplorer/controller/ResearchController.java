
package com.marsexplorer.controller;

import com.marsexplorer.entity.Mission;
import com.marsexplorer.entity.Research;
import com.marsexplorer.service.MissionService;
import com.marsexplorer.service.ResearchService;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ResearchController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private ResearchService researchService;

    @EJB
    private MissionService missionService;

    private Research research = new Research();

    private Long selectedId;
    private Long selectedMissionId;

    public List<Research> getResearches() {
        return researchService.findAll();
    }

    public List<Mission> getMissions() {
        return missionService.findAll();
    }

    public Research getResearch() {
        return research;
    }

    public Long getSelectedId() {
        return selectedId;
    }

    public Long getSelectedMissionId() {
        return selectedMissionId;
    }

    public void setSelectedMissionId(Long selectedMissionId) {
        this.selectedMissionId = selectedMissionId;
    }

    public void save() {
        Mission mission = missionService.findById(selectedMissionId);
        research.setMission(mission);

        if (selectedId == null) {
            researchService.create(research);
        } else {
            researchService.update(selectedId, research);
        }

        cancel();
    }

    public void edit(Research selectedResearch) {
        research = new Research(
                selectedResearch.getTitle(),
                selectedResearch.getDescription(),
                selectedResearch.getResearchDate(),
                selectedResearch.getMission()
        );

        selectedId = selectedResearch.getId();
        selectedMissionId = selectedResearch.getMission().getId();
    }

    public void delete(Long id) {
        researchService.delete(id);
    }

    public void cancel() {
        research = new Research();
        selectedId = null;
        selectedMissionId = null;
    }
}
