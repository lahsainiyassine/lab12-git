package com.example.user.controller;
import com.example.user.model.User;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/users") public class UserController { private static final Map<Long, User> users = new HashMap<>(); private static long idCounter = 1; @GetMapping public List<User> getAllUsers(){ return new ArrayList<>(users.values()); } @GetMapping("/{id}") public User getUserById(@PathVariable Long id){ User u = users.get(id); if(u==null) throw new RuntimeException("User not found"); return u; } @PostMapping public User createUser(@RequestBody User u){ u.setId(idCounter++); users.put(u.getId(), u); return u; } }
