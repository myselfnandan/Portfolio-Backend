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

import com.portfolio.Personal_Portfolio.dtos.ProjectRB;
import com.portfolio.Personal_Portfolio.service.ProjectsService;

@RestController
@RequestMapping("/api/portfolio")
public class ProjectsController {
  @Autowired
  ProjectsService service;

  @PostMapping("/projects/save")
  @PreAuthorize("hasAuthority('ADMIN')")
  public ResponseEntity<?> saveProject(@RequestBody ProjectRB rb){
    try{
      service.savePD(rb);
      return new ResponseEntity<>("Projects Updated Succesfully!",HttpStatus.CREATED);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }

  @GetMapping("/projects/view")
  public ResponseEntity<?> getProjects(){
    try{
      List<ProjectRB> response = service.getAllProjects();
      return new ResponseEntity<>(response, HttpStatus.OK);
    }catch(Exception e){
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something Went Wrong:"+e.getMessage());
    }
  }
}
