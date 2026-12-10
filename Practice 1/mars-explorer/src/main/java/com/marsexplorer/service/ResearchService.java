
package com.marsexplorer.service;

import com.marsexplorer.entity.Mission;
import com.marsexplorer.entity.Research;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class ResearchService {

    @PersistenceContext(unitName = "MarsExplorerPU")
    private EntityManager entityManager;

    //получение списка всех исследований
    public List<Research> findAll() {
        return entityManager
                .createQuery(
                        "SELECT r FROM Research r ORDER BY r.id",
                        Research.class
                )
                .getResultList();
    }

    //получение исследования по id
    public Research findById(Long id) {
        return entityManager.find(Research.class, id);
    }

    //добавление нового исследования
    public void create(Research research) {
        Long missionId = research.getMission().getId();

        Mission mission = entityManager.find(Mission.class, missionId);

        if (mission == null) {
            throw new EntityNotFoundException(
                    "Миссия с ID " + missionId + " не найдена"
            );
        }

        research.setMission(mission);
        entityManager.persist(research);
    }

    //редактирование существующего исследования
    public Research update(Long id, Research updatedResearch) {
        Research research = entityManager.find(Research.class, id);

        if (research == null) {
            throw new EntityNotFoundException(
                    "Исследование с ID " + id + " не найдено"
            );
        }

        Long missionId = updatedResearch.getMission().getId();

        Mission mission = entityManager.find(Mission.class, missionId);

        if (mission == null) {
            throw new EntityNotFoundException(
                    "Миссия с ID " + missionId + " не найдена"
            );
        }

        research.setTitle(updatedResearch.getTitle());
        research.setDescription(updatedResearch.getDescription());
        research.setResearchDate(updatedResearch.getResearchDate());
        research.setMission(mission);

        return research;
    }

    //удаление исследования
    public void delete(Long id) {
        Research research = entityManager.find(Research.class, id);

        if (research == null) {
            throw new EntityNotFoundException(
                    "Исследование с ID " + id + " не найдено"
            );
        }

        entityManager.remove(research);
    }
}
