package com.marsexplorer.controller;

import com.marsexplorer.model.Research;
import com.marsexplorer.service.ResearchService;
import com.marsexplorer.service.MissionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/researches")
public class ResearchController {

    private final ResearchService researchService;
    private final MissionService missionService;

    public ResearchController(ResearchService researchService,
                              MissionService missionService) {
        this.researchService = researchService;
        this.missionService = missionService;
    }

    @GetMapping
    public String listResearches(Model model) {
        model.addAttribute("researches", researchService.findAll());
        return "researches/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("research", new Research());
        model.addAttribute("missions", missionService.findAll());
        return "researches/form";
    }

    @PostMapping
    public String saveResearch(@ModelAttribute Research research,
                               @RequestParam Long missionId) {

        research.setMission(missionService.findById(missionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid mission ID: " + missionId)));

        researchService.save(research);
        return "redirect:/researches";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Research research = researchService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid research ID: " + id));

        model.addAttribute("research", research);
        model.addAttribute("missions", missionService.findAll());
        return "researches/form";
    }

    @PostMapping("/delete/{id}")
    public String deleteResearch(@PathVariable Long id) {
        researchService.deleteById(id);
        return "redirect:/researches";
    }
}