package com.example.flowerdelivery.controller;

import com.example.flowerdelivery.model.AppUser;
import com.example.flowerdelivery.model.Flower;
import com.example.flowerdelivery.repository.CustomerOrderRepository;
import com.example.flowerdelivery.service.FlowerService;
import com.example.flowerdelivery.service.RegistrationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebsiteController {
    private final FlowerService flowers;
    private final RegistrationService registration;
    private final CustomerOrderRepository orders;

    public WebsiteController(FlowerService flowers, RegistrationService registration, CustomerOrderRepository orders) {
        this.flowers = flowers;
        this.registration = registration;
        this.orders = orders;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredFlowers", flowers.featured());
        return "index";
    }

    @GetMapping("/flowers")
    public String catalog(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("flowers", q == null || q.isBlank() ? flowers.all() : flowers.search(q.trim()));
        model.addAttribute("query", q == null ? "" : q);
        return "flowers";
    }

    @GetMapping("/flowers/{id}")
    public String flowerDetails(@PathVariable Long id, Model model) {
        model.addAttribute("flower", flowers.get(id));
        return "flower-details";
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegisterForm form, BindingResult result, Model model) {
        if (result.hasErrors()) return "register";
        try {
            registration.register(form.username, form.password, form.fullName, form.email);
            return "redirect:/login?registered";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("registrationError", ex.getMessage());
            return "register";
        }
    }

    @GetMapping("/orders")
    public String myOrders(Authentication authentication, Model model) {
        model.addAttribute("orders", orders.findByCustomerUsernameOrderByCreatedAtDesc(authentication.getName()));
        return "orders";
    }

    public static class RegisterForm {
        @NotBlank public String username;
        @NotBlank @Size(min = 8, message = "Password must contain at least 8 characters") public String password;
        @NotBlank public String fullName;
        @NotBlank @Email public String email;
    }
}
