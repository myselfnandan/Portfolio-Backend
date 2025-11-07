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

import com.portfolio.Personal_Portfolio.dtos.TechnicalSkillsRB;
import com.portfolio.Personal_Portfolio.service.TechnicalSkillService;

@RestController
@RequestMapping("/api/portfolio")
public class TechnicalSkillsController {
  @Autowired
  TechnicalSkillService service;

  @PostMapping("/skills/save")
  @PreAuthorize("hasAuthority('ADMIN')")
  public ResponseEntity<?> saveTSkills(@RequestBody TechnicalSkillsRB rb){
    try{
      service.saveTSkill(rb);
      return new ResponseEntity<>("Technical Skills Updated Succesfully!",HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }

  @GetMapping("/technicalSkills/view")
  public ResponseEntity<?> getTechnicalSkills(){
    try{
      List<TechnicalSkillsRB> response = service.getAllTechnicalSkills();
      return new ResponseEntity<>(response, HttpStatus.OK);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }
}
