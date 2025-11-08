package com.portfolio.Personal_Portfolio.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portfolio.Personal_Portfolio.dtos.SignInRB;
import com.portfolio.Personal_Portfolio.dtos.SignInResponseBody;
import com.portfolio.Personal_Portfolio.dtos.UserRB;
import com.portfolio.Personal_Portfolio.dtos.VisitorRB;
import com.portfolio.Personal_Portfolio.model.User;
import com.portfolio.Personal_Portfolio.security.JwtUtil;
import com.portfolio.Personal_Portfolio.service.CommonService;
import com.portfolio.Personal_Portfolio.service.MailService;
import com.portfolio.Personal_Portfolio.service.UserService;

@RestController
@RequestMapping("/api/portfolio")
public class UserController {

  @Autowired
  UserService userService;

  @Autowired
  CommonService cService;

  @Autowired
  JwtUtil jwtUtil;

  @Autowired
  MailService mailService;

  @PostMapping("/register")
  public ResponseEntity<String> saveUser(@RequestBody UserRB userRB){
    try{
      userService.saveUser(userRB);
      return new ResponseEntity<>("Admin Created Succesfully!", HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Somrthing Went Wrong :"+ e.getMessage());
    }
  }

  @PostMapping("/save/visitor")
  public ResponseEntity<String> saveVisitor(@RequestBody VisitorRB rb){
    try{
      User visitor = userService.saveVisitor(rb);
      mailService.sendThankingMailToVisitor(visitor);
      return new ResponseEntity<>("Visitor Created Succesfully!", HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Somrthing Went Wrong :"+ e.getMessage());
    }
  }
  
 @PostMapping("/signIn")
public ResponseEntity<?> signInUser(@RequestBody SignInRB rb) {
    String email = rb.getEmail();
    String password = rb.getPassword();

    User user = cService.isValid(email, password);
    if (user != null) {
      String userRole = user.getUserType();
      String name = user.getName();

      String token = jwtUtil.generateToken(user);

      SignInResponseBody responseBody = new SignInResponseBody();
        responseBody.setToken(token);
        responseBody.setRole(userRole);
        responseBody.setName(name);
        mailService.sendThankingMailToVisitor(user);

        return ResponseEntity.ok(responseBody);
    } else {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
        .body(Map.of("error", "Invalid Credentials"));
    }
}
}
