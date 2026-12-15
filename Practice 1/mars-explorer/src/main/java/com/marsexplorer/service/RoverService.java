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

    public List<Rover> findAll() {
        return entityManager
                .createQuery("SELECT r FROM Rover r ORDER BY r.id", Rover.class)
                .getResultList();
    }

    public Rover findById(Long id) {
        return entityManager.find(Rover.class, id);
    }

    public void create(Rover rover) {
        validateRover(rover, null);
        rover.setName(rover.getName().trim());
        entityManager.persist(rover);
    }

    public Rover update(Long id, Rover updatedRover) {
        Rover rover = entityManager.find(Rover.class, id);

        if (rover == null) {
            throw new EntityNotFoundException(
                    "Марсоход с ID " + id + " не найден."
            );
        }

        validateRover(updatedRover, id);

        rover.setName(updatedRover.getName().trim());
        rover.setLaunchYear(updatedRover.getLaunchYear());
        rover.setStatus(updatedRover.getStatus());
        rover.setLandingDate(updatedRover.getLandingDate());

        return rover;
    }

    public void delete(Long id) {
        Rover rover = entityManager.find(Rover.class, id);

        if (rover == null) {
            throw new EntityNotFoundException(
                    "Марсоход с ID " + id + " не найден."
            );
        }

        Long missionCount = entityManager.createQuery(
                "SELECT COUNT(m) FROM Mission m WHERE m.rover.id = :roverId",
                Long.class
        ).setParameter("roverId", id).getSingleResult();

        if (missionCount > 0) {
            throw new IllegalStateException(
                    "Нельзя удалить марсоход: с ним связано миссий: "
                            + missionCount + ". Сначала удалите или переназначьте эти миссии."
            );
        }

        entityManager.remove(rover);
    }

    private void validateRover(Rover rover, Long excludedId) {
        if (rover.getName() == null || rover.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Введите название марсохода."
            );
        }

        if (rover.getLaunchYear() == null ||
                rover.getLaunchYear() < 1950 ||
                rover.getLaunchYear() > 2100) {
            throw new IllegalArgumentException(
                    "Год запуска должен быть в диапазоне от 1950 до 2100."
            );
        }

        if (rover.getStatus() == null || rover.getStatus().isBlank()) {
            throw new IllegalArgumentException(
                    "Выберите статус марсохода."
            );
        }

        String query = "SELECT COUNT(r) FROM Rover r WHERE LOWER(r.name) = LOWER(:name)";
        if (excludedId != null) {
            query += " AND r.id <> :excludedId";
        }

        var typedQuery = entityManager.createQuery(query, Long.class)
                .setParameter("name", rover.getName().trim());

        if (excludedId != null) {
            typedQuery.setParameter("excludedId", excludedId);
        }

        if (typedQuery.getSingleResult() > 0) {
            throw new IllegalArgumentException(
                    "Марсоход с таким названием уже существует. Укажите другое название."
            );
        }
    }
}