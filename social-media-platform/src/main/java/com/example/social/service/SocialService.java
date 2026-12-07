package com.example.social.service;
import com.example.social.model.*;
import com.example.social.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
public class SocialService {
 public final UserRepository users; public final PostRepository posts; public final FollowRepository follows;
 public final LikeRepository likes; public final CommentRepository comments; public final NotificationRepository notifications;
 public SocialService(UserRepository u,PostRepository p,FollowRepository f,LikeRepository l,CommentRepository c,NotificationRepository n){
  users=u;posts=p;follows=f;likes=l;comments=c;notifications=n;
 }
 public AppUser current(String username){return users.findByUsername(username).orElseThrow();}
 public List<Post> feed(AppUser u){
  Set<AppUser> people=new HashSet<>(); people.add(u);
  follows.findByFollower(u).forEach(f->people.add(f.getFollowing()));
  return posts.findByAuthorInOrderByCreatedAtDesc(people);
 }
 @Transactional public void toggleLike(AppUser u,Post p){
  var existing=likes.findByUserAndPost(u,p);
  if(existing.isPresent()) likes.delete(existing.get());
  else {PostLike l=new PostLike();l.setUser(u);l.setPost(p);likes.save(l);notify(p.getAuthor(),u,"liked your post",p.getId());}
 }
 @Transactional public void follow(AppUser a,AppUser b){
  if(a.getId().equals(b.getId()))return;
  if(follows.existsByFollowerAndFollowing(a,b)){
   follows.findByFollowerAndFollowing(a,b).ifPresent(follows::delete);
  }else{
   Follow f=new Follow();f.setFollower(a);f.setFollowing(b);follows.save(f);notify(b,a,"started following you",null);
  }
 }
 public void notify(AppUser recipient,AppUser actor,String message,Long postId){
  if(recipient.getId().equals(actor.getId()))return;
  Notification n=new Notification();n.setRecipient(recipient);n.setActor(actor);n.setMessage(message);n.setPostId(postId);notifications.save(n);
 }
}
