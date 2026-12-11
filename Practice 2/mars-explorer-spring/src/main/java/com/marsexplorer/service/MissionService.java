package com.marsexplorer.service;

import com.marsexplorer.model.Mission;
import com.marsexplorer.repository.MissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MissionService {

    private final MissionRepository missionRepository;

    public MissionService(MissionRepository missionRepository) {
        this.missionRepository = missionRepository;
    }

    public List<Mission> findAll() {
        return missionRepository.findAll();
    }

    public Optional<Mission> findById(Long id) {
        return missionRepository.findById(id);
    }

    public Mission save(Mission mission) {
        return missionRepository.save(mission);
    }

    public void deleteById(Long id) {
        missionRepository.deleteById(id);
    }
}