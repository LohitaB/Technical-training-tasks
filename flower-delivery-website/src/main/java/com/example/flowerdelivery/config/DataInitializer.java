package com.example.flowerdelivery.config;

import com.example.flowerdelivery.model.AppUser;
import com.example.flowerdelivery.model.Flower;
import com.example.flowerdelivery.repository.FlowerRepository;
import com.example.flowerdelivery.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedData(FlowerRepository flowers, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByUsername("admin")) {
                users.save(new AppUser("admin", encoder.encode("Admin@123"),
                        "Flower Shop Admin", "admin@petalparadise.local", "ROLE_ADMIN"));
            }
            if (flowers.count() == 0) {
                flowers.saveAll(List.of(
                    new Flower("Crimson Rose Bouquet", "A timeless bouquet of fresh red roses, wrapped with care.", new BigDecimal("899.00"), "Roses", "https://images.unsplash.com/photo-1548094967-e25a127d1d4c?w=900", 30, true),
                    new Flower("Pastel Tulip Bunch", "Soft pastel tulips arranged for birthdays and thoughtful surprises.", new BigDecimal("1199.00"), "Tulips", "https://images.unsplash.com/photo-1520763185298-1b434c919102?w=900", 24, true),
                    new Flower("Sunshine Sunflowers", "Bright sunflowers that bring warmth and happiness to any room.", new BigDecimal("749.00"), "Sunflowers", "https://images.unsplash.com/photo-1470252649378-9c29740c9fa8?w=900", 18, true),
                    new Flower("Blush Pink Roses", "Elegant pink roses for anniversaries, celebrations and just because.", new BigDecimal("999.00"), "Roses", "https://images.unsplash.com/photo-1494972308805-463bc619d34e?w=900", 22, false),
                    new Flower("White Lily Elegance", "A graceful lily arrangement with a clean, delicate fragrance.", new BigDecimal("1399.00"), "Lilies", "https://images.unsplash.com/photo-1490750967868-88aa4486c946?w=900", 12, false),
                    new Flower("Mixed Garden Bouquet", "A colourful seasonal mix of blooms, selected by our florists.", new BigDecimal("1099.00"), "Mixed", "https://images.unsplash.com/photo-1494626750147-4a9e6b6c7d3f?w=900", 16, false)
                ));
            }
        };
    }
}
