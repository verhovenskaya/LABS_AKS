package com.marsexplorer.controller;

import com.marsexplorer.model.Rover;
import com.marsexplorer.service.RoverService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
                .orElseThrow(() -> new IllegalArgumentException("Invalid rover ID: " + id));

        model.addAttribute("rover", rover);
        return "rovers/form";
    }

    @PostMapping("/delete/{id}")
    public String deleteRover(@PathVariable Long id) {
        roverService.deleteById(id);
        return "redirect:/rovers";
    }
}