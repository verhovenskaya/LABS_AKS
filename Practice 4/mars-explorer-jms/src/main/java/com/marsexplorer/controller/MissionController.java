package com.marsexplorer.controller;

import com.marsexplorer.model.Mission;
import com.marsexplorer.service.MissionService;
import com.marsexplorer.service.RoverService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/missions")
public class MissionController {

    private final MissionService missionService;
    private final RoverService roverService;

    public MissionController(MissionService missionService,
                             RoverService roverService) {
        this.missionService = missionService;
        this.roverService = roverService;
    }

    @GetMapping
    public String listMissions(Model model) {
        model.addAttribute("missions", missionService.findAll());
        return "missions/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("mission", new Mission());
        model.addAttribute("rovers", roverService.findAll());
        return "missions/form";
    }

    @PostMapping
    public String saveMission(@ModelAttribute Mission mission,
                              @RequestParam Long roverId) {

        mission.setRover(roverService.findById(roverId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid rover ID: " + roverId)));

        missionService.save(mission);
        return "redirect:/missions";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Mission mission = missionService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid mission ID: " + id));

        model.addAttribute("mission", mission);
        model.addAttribute("rovers", roverService.findAll());
        return "missions/form";
    }

    @PostMapping("/delete/{id}")
    public String deleteMission(@PathVariable Long id) {
        missionService.deleteById(id);
        return "redirect:/missions";
    }
}