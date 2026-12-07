package com.example.social.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Comment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser author;
 @ManyToOne(optional=false) private Post post;
 @Column(nullable=false,length=1000) private String content;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getAuthor(){return author;} public void setAuthor(AppUser v){author=v;}
 public Post getPost(){return post;} public void setPost(Post v){post=v;}
 public String getContent(){return content;} public void setContent(String v){content=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
