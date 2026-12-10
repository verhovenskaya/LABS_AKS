
package com.marsexplorer.controller;

import com.marsexplorer.entity.Rover;
import com.marsexplorer.service.RoverService;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class RoverController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private RoverService roverService;

    private Rover rover = new Rover();

    private Long selectedId;

    public List<Rover> getRovers() {
        return roverService.findAll();
    }

    public Rover getRover() {
        return rover;
    }

    public void setRover(Rover rover) {
        this.rover = rover;
    }

    public Long getSelectedId() {
        return selectedId;
    }

    public void setSelectedId(Long selectedId) {
        this.selectedId = selectedId;
    }

    public void save() {
        if (rover.getId() == null) {
            roverService.create(rover);
        } else {
            roverService.update(rover.getId(), rover);
        }

        rover = new Rover();
    }

    public void edit(Rover selectedRover) {
        rover = new Rover(
                selectedRover.getName(),
                selectedRover.getLaunchYear(),
                selectedRover.getStatus(),
                selectedRover.getLandingDate()
        );

        selectedId = selectedRover.getId();
    }

    public void delete(Long id) {
        roverService.delete(id);
    }

    public void cancel() {
        rover = new Rover();
        selectedId = null;
    }
}
