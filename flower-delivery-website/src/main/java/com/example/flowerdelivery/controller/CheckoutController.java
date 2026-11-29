package com.example.flowerdelivery.controller;

import com.example.flowerdelivery.model.CustomerOrder;
import com.example.flowerdelivery.service.OrderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {
    private final OrderService orderService;

    public CheckoutController(OrderService orderService) { this.orderService = orderService; }

    @GetMapping
    public String checkout(HttpSession session, Model model) {
        Map<Long, Integer> cart = getCart(session);
        if (cart.isEmpty()) return "redirect:/cart";
        model.addAttribute("form", new CheckoutForm());
        return "checkout";
    }

    @PostMapping
    public String place(@ModelAttribute("form") CheckoutForm form, Authentication authentication,
                        HttpSession session, Model model) {
        try {
            CustomerOrder order = orderService.placeOrder(authentication.getName(), form.customerName,
                    form.phone, form.address, getCart(session));
            session.removeAttribute("flowerCart");
            return "redirect:/checkout/success/" + order.getId();
        } catch (IllegalArgumentException ex) {
            model.addAttribute("checkoutError", ex.getMessage());
            return "checkout";
        }
    }

    @GetMapping("/success/{id}")
    public String success(@PathVariable Long id, Model model) {
        model.addAttribute("orderId", id);
        return "order-success";
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getCart(HttpSession session) {
        Object value = session.getAttribute("flowerCart");
        return value == null ? new LinkedHashMap<>() : (Map<Long, Integer>) value;
    }

    public static class CheckoutForm {
        @NotBlank public String customerName;
        @NotBlank public String phone;
        @NotBlank public String address;
    }
}
