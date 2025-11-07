package com.portfolio.Personal_Portfolio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.dtos.PersonalDetailsRB;
import com.portfolio.Personal_Portfolio.dtos.ProjectRB;
import com.portfolio.Personal_Portfolio.repository.ProjectsRepository;
import com.portfolio.Personal_Portfolio.utility.MappingUtility;

@Service
public class ProjectsService {
  @Autowired
  ProjectsRepository repo;

  @Autowired
  MappingUtility map;

  public void savePD(ProjectRB rb){
    repo.save(map.mapPRBToProjects(rb));
  }

  public List<ProjectRB> getAllProjects(){
    return repo.findAll().stream()
            .map(map :: mapProjectToProjectResponseBody)
            .collect(Collectors.toList());
  }
}
