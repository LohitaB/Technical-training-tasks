package com.example.social.repo;
import com.example.social.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface FollowRepository extends JpaRepository<Follow,Long> {
 Optional<Follow> findByFollowerAndFollowing(AppUser a,AppUser b);
 List<Follow> findByFollower(AppUser a); List<Follow> findByFollowing(AppUser a);
 long countByFollower(AppUser a); long countByFollowing(AppUser a);
 boolean existsByFollowerAndFollowing(AppUser a,AppUser b);
}
