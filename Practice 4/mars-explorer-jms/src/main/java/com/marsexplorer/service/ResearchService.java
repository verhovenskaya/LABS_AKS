package com.marsexplorer.service;

import com.marsexplorer.model.Research;
import com.marsexplorer.repository.ResearchRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResearchService {

    private final ResearchRepository researchRepository;
    private final ChangeEventPublisher eventPublisher;

    public ResearchService(ResearchRepository researchRepository,
                           ChangeEventPublisher eventPublisher) {
        this.researchRepository = researchRepository;
        this.eventPublisher = eventPublisher;
    }

    public List<Research> findAll() {
        return researchRepository.findAll();
    }

    public Optional<Research> findById(Long id) {
        return researchRepository.findById(id);
    }

    public Research save(Research research) {
        boolean isNew = research.getId() == null
                || !researchRepository.existsById(research.getId());

        Research saved = researchRepository.save(research);

        Long missionId = saved.getMission() != null
                ? saved.getMission().getId() : null;

        String eventType = isNew ? "INSERT" : "UPDATE";
        String details = String.format(
                "Исследование: title=%s, description=%s, researchDate=%s, missionId=%s",
                saved.getTitle(),
                saved.getDescription(),
                saved.getResearchDate(),
                missionId
        );

        eventPublisher.publish(
                eventType, "Research", saved.getId(), details
        );

        return saved;
    }

    public void deleteById(Long id) {
        Optional<Research> optional = researchRepository.findById(id);

        if (optional.isPresent()) {
            Research research = optional.get();

            String details = String.format(
                    "Удалено исследование: title=%s, description=%s, missionId=%s",
                    research.getTitle(),
                    research.getDescription(),
                    research.getMission() != null
                            ? research.getMission().getId() : null
            );

            researchRepository.deleteById(id);

            eventPublisher.publish("DELETE", "Research", id, details);
        }
    }
}
