package com.example.social.controller;
import com.example.social.model.AppUser;
import com.example.social.repo.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
@Controller
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthController(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 @GetMapping("/login") String login(){return "login";}
 @GetMapping("/register") String register(Model m){m.addAttribute("form",new RegisterForm());return "register";}
 @PostMapping("/register") String create(@Valid @ModelAttribute("form") RegisterForm f,BindingResult result,Model m){
  if(users.existsByUsername(f.username))result.rejectValue("username","duplicate","Username already exists");
  if(users.existsByEmail(f.email))result.rejectValue("email","duplicate","Email already exists");
  if(result.hasErrors())return "register";
  AppUser u=new AppUser();u.setUsername(f.username);u.setEmail(f.email);u.setDisplayName(f.displayName);
  u.setPassword(encoder.encode(f.password));users.save(u);return "redirect:/login?registered";
 }
 public static class RegisterForm{
  @NotBlank @Size(min=3,max=40) public String username;
  @NotBlank @Email public String email;
  @NotBlank @Size(min=8,max=72) public String password;
  @NotBlank public String displayName;
  public String getUsername(){return username;} public void setUsername(String v){username=v;}
  public String getEmail(){return email;} public void setEmail(String v){email=v;}
  public String getPassword(){return password;} public void setPassword(String v){password=v;}
  public String getDisplayName(){return displayName;} public void setDisplayName(String v){displayName=v;}
 }
}
