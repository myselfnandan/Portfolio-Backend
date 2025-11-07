package com.portfolio.Personal_Portfolio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.dtos.TechnicalSkillsRB;
import com.portfolio.Personal_Portfolio.repository.TechnicalSkillsRepository;
import com.portfolio.Personal_Portfolio.utility.MappingUtility;

@Service
public class TechnicalSkillService {
  @Autowired
  TechnicalSkillsRepository repo;

  @Autowired
  MappingUtility map;

  public void saveTSkill(TechnicalSkillsRB rb){
    repo.save(map.mapTSRBToTS(rb));
  }

  public List<TechnicalSkillsRB> getAllTechnicalSkills(){
    return repo.findAll().stream()
            .map(map :: mapTSToTSResponseBody)
            .collect(Collectors.toList());
  }
}
