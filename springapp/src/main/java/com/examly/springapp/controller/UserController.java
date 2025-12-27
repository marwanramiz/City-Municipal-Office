package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user){
        User savedUser = userService.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    } 
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user){
        return userService.updateUser(id, user);
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public Page<User> getUsersPage(@PathVariable int pageNumber,@PathVariable int pageSize){
        return userService.getUsers(pageNumber, pageSize);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<Object> getUsersByRole(@PathVariable String role){
        List<User> userss = userService.getUsersByRole(role);
        if(userss.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No users found with role: "+role);
        }
        return ResponseEntity.ok(userss);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<Object> getUserByEmail(@PathVariable String email){
        User newUser = userService.getUserByEmail(email);
        if(newUser==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with email: "+email);
        }
        return ResponseEntity.ok(newUser);
    }
}
