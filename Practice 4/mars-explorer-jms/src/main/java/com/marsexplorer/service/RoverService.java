package com.marsexplorer.service;

import com.marsexplorer.model.Rover;
import com.marsexplorer.repository.RoverRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoverService {

    private final RoverRepository roverRepository;
    private final ChangeEventPublisher eventPublisher;

    public RoverService(RoverRepository roverRepository,
                        ChangeEventPublisher eventPublisher) {
        this.roverRepository = roverRepository;
        this.eventPublisher = eventPublisher;
    }

    public List<Rover> findAll() {
        return roverRepository.findAll();
    }

    public Optional<Rover> findById(Long id) {
        return roverRepository.findById(id);
    }

    public Rover save(Rover rover) {
        boolean isNew = rover.getId() == null
                || !roverRepository.existsById(rover.getId());

        Rover saved = roverRepository.save(rover);

        String eventType = isNew ? "INSERT" : "UPDATE";
        String details = String.format(
                "Марсоход: name=%s, launchYear=%s, status=%s, landingDate=%s",
                saved.getName(),
                saved.getLaunchYear(),
                saved.getStatus(),
                saved.getLandingDate()
        );

        eventPublisher.publish(
                eventType, "Rover", saved.getId(), details
        );

        return saved;
    }

    public void deleteById(Long id) {
        Optional<Rover> optional = roverRepository.findById(id);

        if (optional.isPresent()) {
            Rover rover = optional.get();

            String details = String.format(
                    "Удалён марсоход: name=%s, launchYear=%s, status=%s, landingDate=%s",
                    rover.getName(),
                    rover.getLaunchYear(),
                    rover.getStatus(),
                    rover.getLandingDate()
            );

            roverRepository.deleteById(id);

            eventPublisher.publish("DELETE", "Rover", id, details);
        }
    }
}
