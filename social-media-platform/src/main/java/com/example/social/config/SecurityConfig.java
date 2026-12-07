package com.example.social.config;
import com.example.social.service.CustomUserDetailsService;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean DaoAuthenticationProvider authenticationProvider(CustomUserDetailsService service,PasswordEncoder encoder){
  DaoAuthenticationProvider p=new DaoAuthenticationProvider(service); p.setPasswordEncoder(encoder); return p;
 }
 @Bean SecurityFilterChain filterChain(HttpSecurity http,DaoAuthenticationProvider provider)throws Exception{
  http.authenticationProvider(provider).authorizeHttpRequests(a->a
   .requestMatchers("/","/register","/login","/css/**","/uploads/**","/h2-console/**").permitAll()
   .requestMatchers("/admin/**").hasRole("ADMIN").anyRequest().authenticated())
   .formLogin(f->f.loginPage("/login").defaultSuccessUrl("/",true).permitAll())
   .logout(l->l.logoutSuccessUrl("/").permitAll())
   .csrf(c->c.ignoringRequestMatchers("/h2-console/**"))
   .headers(h->h.frameOptions(f->f.sameOrigin()));
  return http.build();
 }
}
