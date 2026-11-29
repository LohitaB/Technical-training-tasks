package com.example.flowerdelivery.controller;

import com.example.flowerdelivery.model.Flower;
import com.example.flowerdelivery.repository.CustomerOrderRepository;
import com.example.flowerdelivery.service.FlowerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final FlowerService flowers;
    private final CustomerOrderRepository orders;

    public AdminController(FlowerService flowers, CustomerOrderRepository orders) {
        this.flowers = flowers;
        this.orders = orders;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("flowers", flowers.all());
        model.addAttribute("orders", orders.findAll());
        return "admin";
    }

    @GetMapping("/flowers/new")
    public String newFlower(Model model) {
        model.addAttribute("flower", new FlowerForm());
        return "flower-form";
    }

    @PostMapping("/flowers")
    public String createFlower(@Valid @ModelAttribute("flower") FlowerForm form, BindingResult result) {
        if (result.hasErrors()) return "flower-form";
        flowers.save(form.toFlower());
        return "redirect:/admin";
    }

    @GetMapping("/flowers/{id}/edit")
    public String editFlower(@PathVariable Long id, Model model) {
        Flower f = flowers.get(id);
        FlowerForm form = new FlowerForm();
        form.name = f.getName(); form.description = f.getDescription(); form.price = f.getPrice();
        form.category = f.getCategory(); form.imageUrl = f.getImageUrl(); form.stock = f.getStock();
        form.featured = f.isFeatured(); form.id = id;
        model.addAttribute("flower", form);
        return "flower-form";
    }

    @PostMapping("/flowers/{id}")
    public String updateFlower(@PathVariable Long id, @Valid @ModelAttribute("flower") FlowerForm form, BindingResult result) {
        if (result.hasErrors()) return "flower-form";
        Flower flower = form.toFlower();
        flower.setName(form.name);
        // Preserve the entity identity when updating.
        Flower current = flowers.get(id);
        current.setName(flower.getName()); current.setDescription(flower.getDescription());
        current.setPrice(flower.getPrice()); current.setCategory(flower.getCategory());
        current.setImageUrl(flower.getImageUrl()); current.setStock(flower.getStock());
        current.setFeatured(flower.isFeatured());
        flowers.save(current);
        return "redirect:/admin";
    }

    @PostMapping("/flowers/{id}/delete")
    public String deleteFlower(@PathVariable Long id) {
        flowers.delete(id);
        return "redirect:/admin";
    }

    public static class FlowerForm {
        public Long id;
        public String name;
        public String description;
        public java.math.BigDecimal price;
        public String category;
        public String imageUrl;
        public int stock;
        public boolean featured;
        public Flower toFlower() {
            return new Flower(name, description, price, category, imageUrl, stock, featured);
        }
    }
}
