package com.marsexplorer.service;

import com.marsexplorer.model.Research;
import com.marsexplorer.repository.ResearchRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResearchService {

    private final ResearchRepository researchRepository;

    public ResearchService(ResearchRepository researchRepository) {
        this.researchRepository = researchRepository;
    }

    public List<Research> findAll() {
        return researchRepository.findAll();
    }

    public Optional<Research> findById(Long id) {
        return researchRepository.findById(id);
    }

    public Research save(Research research) {
        return researchRepository.save(research);
    }

    public void deleteById(Long id) {
        researchRepository.deleteById(id);
    }
}