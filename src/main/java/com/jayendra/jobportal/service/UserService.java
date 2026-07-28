package com.jayendra.jobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jayendra.jobportal.model.User;
import com.jayendra.jobportal.repository.UserJpaRepository;
import com.jayendra.jobportal.repository.UserRepository;


@Service
public class UserService implements UserRepository{
  @Autowired 
  private UserJpaRepository userJpaRepository;

  @Override
  public User addUser(User user){
        return userJpaRepository.save(user);
  }
  @Override
   public List<User> getAllTheUsers(){
    return userJpaRepository.findAll();
  }
  @Override
  public User getUserById(Long id){
    return userJpaRepository.findById(id)
    .orElseThrow(()->new RuntimeException("User not Found"));
  }

  @Override 
  public User updateUserById(Long id, User user){
    User existingUser = userJpaRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("User not Found"));

    existingUser.setFullName(user.getFullName());
    existingUser.setEmail(user.getEmail());
    existingUser.setPassword(user.getPassword());
    existingUser.setRole(user.getRole());

    return userJpaRepository.save(existingUser);
    
  }
  @Override
  public void deleteUser(Long id){
    User exist= userJpaRepository.findById(id)
    .orElseThrow(()-> new RuntimeException("User not Found"));
    userJpaRepository.delete(exist);
    
  }
  
  
}
