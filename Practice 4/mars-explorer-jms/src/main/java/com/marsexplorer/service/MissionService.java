package com.marsexplorer.service;

import com.marsexplorer.model.Mission;
import com.marsexplorer.repository.MissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MissionService {

    private final MissionRepository missionRepository;
    private final ChangeEventPublisher eventPublisher;

    public MissionService(MissionRepository missionRepository,
                          ChangeEventPublisher eventPublisher) {
        this.missionRepository = missionRepository;
        this.eventPublisher = eventPublisher;
    }

    public List<Mission> findAll() {
        return missionRepository.findAll();
    }

    public Optional<Mission> findById(Long id) {
        return missionRepository.findById(id);
    }

    public Mission save(Mission mission) {
        boolean isNew = mission.getId() == null
                || !missionRepository.existsById(mission.getId());

        Mission saved = missionRepository.save(mission);

        Long roverId = saved.getRover() != null
                ? saved.getRover().getId() : null;

        String eventType = isNew ? "INSERT" : "UPDATE";
        String details = String.format(
                "Миссия: name=%s, objective=%s, startDate=%s, endDate=%s, roverId=%s",
                saved.getName(),
                saved.getObjective(),
                saved.getStartDate(),
                saved.getEndDate(),
                roverId
        );

        eventPublisher.publish(
                eventType, "Mission", saved.getId(), details
        );

        return saved;
    }

    public void deleteById(Long id) {
        Optional<Mission> optional = missionRepository.findById(id);

        if (optional.isPresent()) {
            Mission mission = optional.get();

            String details = String.format(
                    "Удалена миссия: name=%s, objective=%s, roverId=%s",
                    mission.getName(),
                    mission.getObjective(),
                    mission.getRover() != null
                            ? mission.getRover().getId() : null
            );

            missionRepository.deleteById(id);

            eventPublisher.publish("DELETE", "Mission", id, details);
        }
    }
}
