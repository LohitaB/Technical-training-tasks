package com.example.flowerdelivery.repository;

import com.example.flowerdelivery.model.Flower;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FlowerRepository extends JpaRepository<Flower, Long> {
    List<Flower> findByFeaturedTrue();
    List<Flower> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(String name, String category);
}
