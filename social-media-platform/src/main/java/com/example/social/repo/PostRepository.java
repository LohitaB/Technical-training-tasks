package com.example.social.repo;
import com.example.social.model.*;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface PostRepository extends JpaRepository<Post,Long> {
 List<Post> findAllByOrderByCreatedAtDesc();
 List<Post> findByAuthorInOrderByCreatedAtDesc(Collection<AppUser> authors);
 List<Post> findByAuthorOrderByCreatedAtDesc(AppUser author);
}
