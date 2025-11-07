package com.portfolio.Personal_Portfolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.dtos.UserRB;
import com.portfolio.Personal_Portfolio.dtos.VisitorRB;
import com.portfolio.Personal_Portfolio.model.User;
import com.portfolio.Personal_Portfolio.repository.UserRepository;
import com.portfolio.Personal_Portfolio.utility.MappingUtility;

@Service
public class UserService {

  @Autowired
  UserRepository userRepository;

  @Autowired
  MappingUtility mappingUtility;

  public void saveUser(UserRB userRB){
    userRepository.save(mappingUtility.mapAdminToUser(userRB));
  }

  public User saveVisitor(VisitorRB visitorRB){
    return userRepository.save(mappingUtility.mapVisitorRBToUser(visitorRB));
  }
}
