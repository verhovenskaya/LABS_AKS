package com.marsexplorer.api;

import com.marsexplorer.model.Mission;
import com.marsexplorer.model.Rover;
import com.marsexplorer.service.MissionService;
import com.marsexplorer.service.RoverService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/missions")
public class MissionRestController {

    private final MissionService missionService;
    private final RoverService roverService;

    public MissionRestController(
            MissionService missionService,
            RoverService roverService) {
        this.missionService = missionService;
        this.roverService = roverService;
    }

    @GetMapping(produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public List<Mission> getAll() {
        return missionService.findAll();
    }

    @GetMapping(value = "/{id}", produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public Mission getById(@PathVariable Long id) {
        return missionService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Mission not found"
                ));
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<Mission> create(@RequestBody Mission mission) {
        mission.setId(null);
        setRover(mission);

        Mission saved = missionService.save(mission);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping(
            value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public Mission update(@PathVariable Long id, @RequestBody Mission mission) {
        missionService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Mission not found"
                ));

        mission.setId(id);
        setRover(mission);

        return missionService.save(mission);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        missionService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Mission not found"
                ));

        missionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void setRover(Mission mission) {
        if (mission.getRover() == null || mission.getRover().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Rover ID is required"
            );
        }

        Rover rover = roverService.findById(mission.getRover().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Rover not found"
                ));

        mission.setRover(rover);
    }
}