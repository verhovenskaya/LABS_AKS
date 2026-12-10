
package com.marsexplorer.service;

import com.marsexplorer.entity.Rover;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@Stateless
public class RoverService {

    @PersistenceContext(unitName = "MarsExplorerPU")
    private EntityManager entityManager;

    //получение списка всех марсоходов
    public List<Rover> findAll() {
        return entityManager
                .createQuery("SELECT r FROM Rover r ORDER BY r.id", Rover.class)
                .getResultList();
    }

    //получение марсохода по id
    public Rover findById(Long id) {
        return entityManager.find(Rover.class, id);
    }

    //добавление нового марсохода
    public void create(Rover rover) {
        entityManager.persist(rover);
    }

    //редактирование существующего марсохода
    public Rover update(Long id, Rover updatedRover) {
        Rover rover = entityManager.find(Rover.class, id);

        if (rover == null) {
            throw new EntityNotFoundException(
                    "Марсоход с ID " + id + " не найден"
            );
        }

        rover.setName(updatedRover.getName());
        rover.setLaunchYear(updatedRover.getLaunchYear());
        rover.setStatus(updatedRover.getStatus());
        rover.setLandingDate(updatedRover.getLandingDate());

        return rover;
    }

    //удаление марсохода
    public void delete(Long id) {
        Rover rover = entityManager.find(Rover.class, id);

        if (rover == null) {
            throw new EntityNotFoundException(
                    "Марсоход с ID " + id + " не найден"
            );
        }

        entityManager.remove(rover);
    }
}
