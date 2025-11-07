package com.portfolio.Personal_Portfolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portfolio.Personal_Portfolio.dtos.PersonalDetailsRB;
import com.portfolio.Personal_Portfolio.service.PersonalDetailsService;

@RestController
@RequestMapping("/api/portfolio")
public class PersonalDetailsController {
  
  @Autowired
  PersonalDetailsService service;

  @PostMapping("/personal-details/save")
  @PreAuthorize("hasAuthority('ADMIN')")
  public ResponseEntity<?> savePD(@RequestBody PersonalDetailsRB rb){
    try{
      service.savePD(rb);
      return new ResponseEntity<>("Personal Details Updated Succesfully!",HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }

  @GetMapping("/personal-details/view")
  public ResponseEntity<?> getPersonalDetails(){
    try{
      List<PersonalDetailsRB> response = service.getAllPersonalDetails();
      return new ResponseEntity<>(response, HttpStatus.OK);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }
}
