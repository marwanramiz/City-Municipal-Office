package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
@Service
public class UserService {

    private final UserRepo repo;
    public UserService(UserRepo repo){
        this.repo=repo;
    }
    
    public Page<User> getUsers(int pageNumber,int pageSize){
      Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("userId").ascending());
      return repo.findAll(pageable);
    }
     public User addUser(User user){
        return repo.save(user);
    }
     public List<User> getAllUsers(){
        return repo.findAll();
    }
     public User getUserById(Long userId){
        return repo.findById(userId).orElse(null);
     }
     public User updateUser(Long userId,User user){
        user.setUserId(userId);
        return repo.save(user);
     }

     public List<User> getUsersByRole(String role){
         return repo.findByRole(role);
     }
     public User getUserByEmail(String email){
         return repo.findByEmail(email);
     }
}
