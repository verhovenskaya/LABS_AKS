package com.marsexplorer.controller;

import com.marsexplorer.entity.Rover;
import com.marsexplorer.service.RoverService;

import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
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

    public String save() {
        try {
            if (selectedId == null) {
                roverService.create(rover);
                addMessage(FacesMessage.SEVERITY_INFO,
                        "Марсоход успешно создан.");
            } else {
                roverService.update(selectedId, rover);
                addMessage(FacesMessage.SEVERITY_INFO,
                        "Изменения успешно сохранены.");
            }

            cancel();
            FacesContext.getCurrentInstance()
                    .getExternalContext()
                    .getFlash()
                    .setKeepMessages(true);

            return "rovers?faces-redirect=true";

        } catch (EJBException | IllegalArgumentException |
                 IllegalStateException e) {
            addMessage(FacesMessage.SEVERITY_ERROR, getErrorMessage(e));
            return null;
        }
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

    public String delete(Long id) {
        try {
            roverService.delete(id);

            addMessage(FacesMessage.SEVERITY_INFO,
                    "Марсоход успешно удалён.");

            FacesContext.getCurrentInstance()
                    .getExternalContext()
                    .getFlash()
                    .setKeepMessages(true);

            return "rovers?faces-redirect=true";

        } catch (EJBException | IllegalArgumentException |
                 IllegalStateException e) {
            addMessage(FacesMessage.SEVERITY_ERROR, getErrorMessage(e));
            return null;
        }
    }

    public void cancel() {
        rover = new Rover();
        selectedId = null;
    }

    private void addMessage(FacesMessage.Severity severity, String text) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(severity, text, null));
    }

    private String getErrorMessage(Exception exception) {
        Throwable cause = exception;

        while (cause != null) {
            if (cause instanceof IllegalArgumentException ||
                    cause instanceof IllegalStateException) {
                return cause.getMessage();
            }
            cause = cause.getCause();
        }

        return "Не удалось выполнить операцию. Проверьте введённые данные "
                + "и наличие связанных записей.";
    }
}