package com.marsexplorer.api;

import com.marsexplorer.model.Mission;
import com.marsexplorer.model.Research;
import com.marsexplorer.service.MissionService;
import com.marsexplorer.service.ResearchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/researches")
public class ResearchRestController {

    private final ResearchService researchService;
    private final MissionService missionService;

    public ResearchRestController(
            ResearchService researchService,
            MissionService missionService) {
        this.researchService = researchService;
        this.missionService = missionService;
    }

    @GetMapping(produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public List<Research> getAll() {
        return researchService.findAll();
    }

    @GetMapping(value = "/{id}", produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public Research getById(@PathVariable Long id) {
        return researchService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Research not found"
                ));
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<Research> create(@RequestBody Research research) {
        research.setId(null);
        setMission(research);

        Research saved = researchService.save(research);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping(
            value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public Research update(@PathVariable Long id, @RequestBody Research research) {
        researchService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Research not found"
                ));

        research.setId(id);
        setMission(research);

        return researchService.save(research);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        researchService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Research not found"
                ));

        researchService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void setMission(Research research) {
        if (research.getMission() == null || research.getMission().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Mission ID is required"
            );
        }

        Mission mission = missionService.findById(research.getMission().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Mission not found"
                ));

        research.setMission(mission);
    }
}