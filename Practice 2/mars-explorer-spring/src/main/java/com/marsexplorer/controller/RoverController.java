package com.marsexplorer.controller;

import com.marsexplorer.model.Rover;
import com.marsexplorer.service.RoverService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rovers")
public class RoverController {

    private final RoverService roverService;

    public RoverController(RoverService roverService) {
        this.roverService = roverService;
    }

    @GetMapping
    public String listRovers(Model model) {
        model.addAttribute("rovers", roverService.findAll());
        return "rovers/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("rover", new Rover());
        return "rovers/form";
    }

    @PostMapping
    public String saveRover(@ModelAttribute Rover rover) {
        roverService.save(rover);
        return "redirect:/rovers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Rover rover = roverService.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid rover ID: " + id));

        System.out.println("Rover ID: " + rover.getId());
        System.out.println("Landing date: " + rover.getLandingDate());

        model.addAttribute("rover", rover);
        return "rovers/form";
    }


    @PostMapping("/delete/{id}")
    public String deleteRover(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            roverService.deleteById(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Марсоход успешно удалён."
            );

        } catch (DataIntegrityViolationException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Нельзя удалить марсоход: с ним связаны миссии. " +
                    "Сначала удалите или переназначьте связанные миссии."
            );

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Не удалось удалить марсоход. Попробуйте ещё раз."
            );
        }

        return "redirect:/rovers";
    }
}
