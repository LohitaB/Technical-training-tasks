package com.example.social.repo;
import com.example.social.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,Long> {
 List<Notification> findTop50ByRecipientOrderByCreatedAtDesc(AppUser u);
}
