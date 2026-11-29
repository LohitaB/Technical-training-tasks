package com.example.flowerdelivery.service;

import com.example.flowerdelivery.model.Flower;
import com.example.flowerdelivery.repository.FlowerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlowerService {
    private final FlowerRepository repository;

    public FlowerService(FlowerRepository repository) {
        this.repository = repository;
    }

    public List<Flower> all() { return repository.findAll(); }
    public List<Flower> featured() { return repository.findByFeaturedTrue(); }
    public List<Flower> search(String query) {
        return repository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(query, query);
    }
    public Flower get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Flower not found"));
    }
    public Flower save(Flower flower) { return repository.save(flower); }
    public void delete(Long id) { repository.deleteById(id); }
}
