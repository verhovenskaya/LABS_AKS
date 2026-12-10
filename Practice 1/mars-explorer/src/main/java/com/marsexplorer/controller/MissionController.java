
package com.marsexplorer.controller;

import com.marsexplorer.entity.Mission;
import com.marsexplorer.entity.Rover;
import com.marsexplorer.service.MissionService;
import com.marsexplorer.service.RoverService;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class MissionController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private MissionService missionService;

    @EJB
    private RoverService roverService;

    private Mission mission = new Mission();

    private Long selectedId;

    public List<Mission> getMissions() {
        return missionService.findAll();
    }

    public List<Rover> getRovers() {
        return roverService.findAll();
    }

    public Mission getMission() {
        return mission;
    }

    public void setMission(Mission mission) {
        this.mission = mission;
    }

    public Long getSelectedId() {
        return selectedId;
    }

    public void setSelectedId(Long selectedId) {
        this.selectedId = selectedId;
    }

    public void save() {
        if (selectedId == null) {
            missionService.create(mission);
        } else {
            missionService.update(selectedId, mission);
        }

        cancel();
    }

    public void edit(Mission selectedMission) {
        mission = new Mission(
                selectedMission.getName(),
                selectedMission.getObjective(),
                selectedMission.getStartDate(),
                selectedMission.getEndDate(),
                selectedMission.getRover()
        );

        selectedId = selectedMission.getId();
    }

    public void delete(Long id) {
        missionService.delete(id);
    }

    public void cancel() {
        mission = new Mission();
        selectedId = null;
    }
}
