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

import com.portfolio.Personal_Portfolio.dtos.AcademicDetailsRB;
import com.portfolio.Personal_Portfolio.service.AcademicDetailsService;

@RestController
@RequestMapping("/api/portfolio")
public class AcademicDetailsController {
  @Autowired
  AcademicDetailsService service;

  @PostMapping("/Academic-details/save")
  @PreAuthorize("hasAuthority('ADMIN')")
  public ResponseEntity<?> saveAD(@RequestBody AcademicDetailsRB rb){
    try{
      service.saveAD(rb);
      return new ResponseEntity<>("Academic Details Updated Succesfully!",HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }

  @GetMapping("/academic-details/view")
  public ResponseEntity<?> getAcademicDetails(){
    try{
      List<AcademicDetailsRB> response = service.getAllAcademicDetails();
      return new ResponseEntity<>(response, HttpStatus.OK);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }
}
