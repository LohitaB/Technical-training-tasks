package com.example.social.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Notification {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser recipient;
 @ManyToOne(optional=false) private AppUser actor;
 @Column(nullable=false,length=300) private String message;
 private Long postId;
 private boolean readFlag=false;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getRecipient(){return recipient;} public void setRecipient(AppUser v){recipient=v;}
 public AppUser getActor(){return actor;} public void setActor(AppUser v){actor=v;}
 public String getMessage(){return message;} public void setMessage(String v){message=v;}
 public Long getPostId(){return postId;} public void setPostId(Long v){postId=v;}
 public boolean isReadFlag(){return readFlag;} public void setReadFlag(boolean v){readFlag=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
