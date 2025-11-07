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

import com.portfolio.Personal_Portfolio.dtos.ContactDetailsRB;
import com.portfolio.Personal_Portfolio.service.ContactDetailsService;

@RestController
@RequestMapping("/api/portfolio")
public class ContactDetailsController {
  @Autowired
  ContactDetailsService service;

  @PostMapping("/conatct/save")
  @PreAuthorize("hasAuthority('ADMIN')")
  public ResponseEntity<?> saveContact(@RequestBody ContactDetailsRB rb){
    try{
      service.saveContactDetails(rb);
      return new ResponseEntity<>("Conatct Details Updated Succesfully!",HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }

  @GetMapping("/contact-details/view")
  public ResponseEntity<?> getContactDetails(){
    try{
      List<ContactDetailsRB> response = service.getAllContactDetails();
      return new ResponseEntity<>(response, HttpStatus.OK);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }
}
