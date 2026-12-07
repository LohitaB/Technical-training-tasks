package com.example.social.config;
import com.example.social.model.AppUser;
import com.example.social.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class DataInitializer {
 @Bean CommandLineRunner seed(UserRepository users,PasswordEncoder encoder){return args->{
  if(!users.existsByUsername("admin")){
   AppUser a=new AppUser();a.setUsername("admin");a.setEmail("admin@social.local");a.setDisplayName("Platform Admin");
   a.setPassword(encoder.encode("Admin@123"));a.setRole("ADMIN");users.save(a);
  }
 };}
}
