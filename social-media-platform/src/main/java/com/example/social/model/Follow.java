package com.example.social.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"follower_id","following_id"}))
public class Follow {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser follower;
 @ManyToOne(optional=false) private AppUser following;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getFollower(){return follower;} public void setFollower(AppUser v){follower=v;}
 public AppUser getFollowing(){return following;} public void setFollowing(AppUser v){following=v;}
}
