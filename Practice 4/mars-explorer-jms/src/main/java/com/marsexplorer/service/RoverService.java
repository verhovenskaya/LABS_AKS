package com.marsexplorer.service;

import com.marsexplorer.model.Rover;
import com.marsexplorer.repository.RoverRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoverService {

    private final RoverRepository roverRepository;

    public RoverService(RoverRepository roverRepository) {
        this.roverRepository = roverRepository;
    }

    public List<Rover> findAll() {
        return roverRepository.findAll();
    }

    public Optional<Rover> findById(Long id) {
        return roverRepository.findById(id);
    }

    public Rover save(Rover rover) {
        return roverRepository.save(rover);
    }

    public void deleteById(Long id) {
        roverRepository.deleteById(id);
    }
}