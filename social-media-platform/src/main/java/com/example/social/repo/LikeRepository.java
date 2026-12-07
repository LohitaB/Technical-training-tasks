package com.example.social.repo;
import com.example.social.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface LikeRepository extends JpaRepository<PostLike,Long> {
 Optional<PostLike> findByUserAndPost(AppUser u,Post p);
 long countByPost(Post p); boolean existsByUserAndPost(AppUser u,Post p);
}
