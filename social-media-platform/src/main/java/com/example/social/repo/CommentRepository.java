package com.example.social.repo;
import com.example.social.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CommentRepository extends JpaRepository<Comment,Long> {
 List<Comment> findByPostOrderByCreatedAtAsc(Post p);
}
