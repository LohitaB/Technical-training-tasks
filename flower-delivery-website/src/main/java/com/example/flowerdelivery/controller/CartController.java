package com.example.flowerdelivery.controller;

import com.example.flowerdelivery.model.Flower;
import com.example.flowerdelivery.service.FlowerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final FlowerService flowers;

    public CartController(FlowerService flowers) { this.flowers = flowers; }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> cart(HttpSession session) {
        Object existing = session.getAttribute("flowerCart");
        if (existing == null) {
            Map<Long, Integer> created = new LinkedHashMap<>();
            session.setAttribute("flowerCart", created);
            return created;
        }
        return (Map<Long, Integer>) existing;
    }

    @PostMapping("/add/{id}")
    public String add(@PathVariable Long id, HttpSession session) {
        Flower flower = flowers.get(id);
        Map<Long, Integer> cart = cart(session);
        int next = cart.getOrDefault(id, 0) + 1;
        if (next <= flower.getStock()) cart.put(id, next);
        return "redirect:/cart";
    }

    @GetMapping
    public String view(HttpSession session, Model model) {
        Map<Long, Integer> cart = cart(session);
        Map<Flower, Integer> items = new LinkedHashMap<>();
        BigDecimal total = BigDecimal.ZERO;
        for (var entry : cart.entrySet()) {
            Flower flower = flowers.get(entry.getKey());
            items.put(flower, entry.getValue());
            total = total.add(flower.getPrice().multiply(BigDecimal.valueOf(entry.getValue())));
        }
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/remove/{id}")
    public String remove(@PathVariable Long id, HttpSession session) {
        cart(session).remove(id);
        return "redirect:/cart";
    }
}
