package com.portfolio.Personal_Portfolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.model.User;
import com.portfolio.Personal_Portfolio.repository.UserRepository;

@Service
public class CommonService {
  @Autowired
  UserRepository userRepository;

  public User isValid(String email, String password){
    User user = userRepository.findByEmail(email);
    if(user == null){
      throw new RuntimeException("User Not Found!");
    }
    if(user != null && user.getEmail().equals(email) && user.getPassword().equals(password)){
      return user;
    }
    return null;
  }
}
