package com.example.social.controller;
import com.example.social.model.*;
import com.example.social.repo.*;
import com.example.social.service.SocialService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
@Controller
public class SocialController {
 private final SocialService social; private final UserRepository users; private final PostRepository posts;
 private final CommentRepository comments; private final LikeRepository likes; private final NotificationRepository notifications;
 public SocialController(SocialService s,UserRepository u,PostRepository p,CommentRepository c,LikeRepository l,NotificationRepository n){
  social=s;users=u;posts=p;comments=c;likes=l;notifications=n;
 }
 private AppUser me(Authentication a){return social.current(a.getName());}
 @GetMapping("/") String home(Authentication auth,Model m){
  if(auth==null){m.addAttribute("posts",posts.findAllByOrderByCreatedAtDesc());return "landing";}
  AppUser u=me(auth);m.addAttribute("posts",social.feed(u));m.addAttribute("me",u);m.addAttribute("form",new PostForm());m.addAttribute("likes",likes);m.addAttribute("comments",comments);return "feed";
 }
 @PostMapping("/posts") String createPost(@Valid @ModelAttribute("form") PostForm f,BindingResult r,Authentication a,Model m){
  if(r.hasErrors()){return home(a,m);}
  Post p=new Post();p.setAuthor(me(a));p.setContent(f.content);p.setImageUrl(f.imageUrl);posts.save(p);return "redirect:/";
 }
 @PostMapping("/posts/{id}/delete") String deletePost(@PathVariable Long id,Authentication a){
  Post p=posts.findById(id).orElseThrow();if(p.getAuthor().getId().equals(me(a).getId())||me(a).getRole().equals("ADMIN"))posts.delete(p);return "redirect:/";
 }
 @PostMapping("/posts/{id}/like") String like(@PathVariable Long id,Authentication a){social.toggleLike(me(a),posts.findById(id).orElseThrow());return "redirect:/";}
 @PostMapping("/posts/{id}/comment") String comment(@PathVariable Long id,@RequestParam String content,Authentication a){
  if(content!=null&&!content.isBlank()&&content.length()<=1000){Post p=posts.findById(id).orElseThrow();Comment c=new Comment();c.setAuthor(me(a));c.setPost(p);c.setContent(content.trim());comments.save(c);social.notify(p.getAuthor(),me(a),"commented on your post",p.getId());}return "redirect:/";
 }
 @GetMapping("/users/{username}") String profile(@PathVariable String username,Authentication a,Model m){
  AppUser target=users.findByUsername(username).orElseThrow();AppUser current=me(a);
  m.addAttribute("profile",target);m.addAttribute("me",current);m.addAttribute("posts",posts.findByAuthorOrderByCreatedAtDesc(target));
  m.addAttribute("followers",social.follows.countByFollowing(target));m.addAttribute("following",social.follows.countByFollower(target));
  m.addAttribute("isFollowing",social.follows.existsByFollowerAndFollowing(current,target));m.addAttribute("likes",likes);m.addAttribute("comments",comments);return "profile";
 }
 @PostMapping("/users/{username}/follow") String follow(@PathVariable String username,Authentication a){
  social.follow(me(a),users.findByUsername(username).orElseThrow());return "redirect:/users/"+username;
 }
 @PostMapping("/profile") String update(@RequestParam String displayName,@RequestParam(required=false) String bio,@RequestParam(required=false) String avatarUrl,Authentication a){
  AppUser u=me(a);u.setDisplayName(displayName);u.setBio(bio);u.setAvatarUrl(avatarUrl);users.save(u);return "redirect:/users/"+u.getUsername();
 }
 @GetMapping("/search") String search(@RequestParam(defaultValue="") String q,Model m){m.addAttribute("q",q);m.addAttribute("results",users.findTop20ByUsernameContainingIgnoreCaseOrDisplayNameContainingIgnoreCase(q,q));return "search";}
 @GetMapping("/notifications") String notifications(Authentication a,Model m){m.addAttribute("items",notifications.findTop50ByRecipientOrderByCreatedAtDesc(me(a)));return "notifications";}
 public static class PostForm{
  @NotBlank @Size(max=2000) public String content; @Size(max=500) public String imageUrl;
  public String getContent(){return content;} public void setContent(String v){content=v;}
  public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 }
}
