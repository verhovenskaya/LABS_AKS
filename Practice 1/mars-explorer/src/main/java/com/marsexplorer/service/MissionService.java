
package com.marsexplorer.service;

import com.marsexplorer.entity.Mission;
import com.marsexplorer.entity.Rover;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class MissionService {

    @PersistenceContext(unitName = "MarsExplorerPU")
    private EntityManager entityManager;

    //получение списка всех миссий
    public List<Mission> findAll() {
        return entityManager
                .createQuery(
                        "SELECT DISTINCT m FROM Mission m " +
                        "JOIN FETCH m.rover " +
                        "ORDER BY m.id",
                        Mission.class
                )
                .getResultList();
    }

    //получение миссии по id
    public Mission findById(Long id) {
        return entityManager.find(Mission.class, id);
    }

    //добавление новой миссии
    public void create(Mission mission) {
        Long roverId = mission.getRover().getId();

        Rover rover = entityManager.find(Rover.class, roverId);

        if (rover == null) {
            throw new EntityNotFoundException(
                    "Марсоход с ID " + roverId + " не найден"
            );
        }

        mission.setRover(rover);
        entityManager.persist(mission);
    }

    //редактирование существующей миссии
    public Mission update(Long id, Mission updatedMission) {
        Mission mission = entityManager.find(Mission.class, id);

        if (mission == null) {
            throw new EntityNotFoundException(
                    "Миссия с ID " + id + " не найдена"
            );
        }

        Long roverId = updatedMission.getRover().getId();

        Rover rover = entityManager.find(Rover.class, roverId);

        if (rover == null) {
            throw new EntityNotFoundException(
                    "Марсоход с ID " + roverId + " не найден"
            );
        }

        mission.setName(updatedMission.getName());
        mission.setObjective(updatedMission.getObjective());
        mission.setStartDate(updatedMission.getStartDate());
        mission.setEndDate(updatedMission.getEndDate());
        mission.setRover(rover);

        return mission;
    }

    //удаление миссии
    public void delete(Long id) {
        Mission mission = entityManager.find(Mission.class, id);

        if (mission == null) {
            throw new EntityNotFoundException(
                    "Миссия с ID " + id + " не найдена"
            );
        }

        entityManager.remove(mission);
    }
}