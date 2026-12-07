package com.example.social.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Post {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser author;
 @Column(length=2000) private String content;
 private String imageUrl;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public AppUser getAuthor(){return author;} public void setAuthor(AppUser v){author=v;}
 public String getContent(){return content;} public void setContent(String v){content=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
