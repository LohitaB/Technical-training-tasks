package com.example.social.controller;
import com.example.social.repo.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/admin")
public class AdminController {
 private final UserRepository users; private final PostRepository posts;
 public AdminController(UserRepository u,PostRepository p){users=u;posts=p;}
 @GetMapping String dashboard(Model m){m.addAttribute("users",users.findAll());m.addAttribute("posts",posts.findAllByOrderByCreatedAtDesc());return "admin";}
 @PostMapping("/users/{id}/role") String role(@PathVariable Long id,@RequestParam String role){
  var u=users.findById(id).orElseThrow();if(role.equals("USER")||role.equals("ADMIN")){u.setRole(role);users.save(u);}return "redirect:/admin";
 }
 @PostMapping("/users/{id}/delete") String delete(@PathVariable Long id){users.deleteById(id);return "redirect:/admin";}
}
