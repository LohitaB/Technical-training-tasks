package com.example.social.service;
import com.example.social.repo.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;
@Service
public class CustomUserDetailsService implements UserDetailsService {
 private final UserRepository users;
 public CustomUserDetailsService(UserRepository users){this.users=users;}
 public UserDetails loadUserByUsername(String username)throws UsernameNotFoundException{
  var u=users.findByUsername(username).orElseThrow(()->new UsernameNotFoundException(username));
  return new org.springframework.security.core.userdetails.User(u.getUsername(),u.getPassword(),
   List.of(new SimpleGrantedAuthority("ROLE_"+u.getRole())));
 }
}
