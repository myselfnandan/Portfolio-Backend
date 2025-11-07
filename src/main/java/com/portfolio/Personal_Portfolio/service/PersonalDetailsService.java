package com.portfolio.Personal_Portfolio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.dtos.PersonalDetailsRB;
import com.portfolio.Personal_Portfolio.repository.PersonalDetailsRepository;
import com.portfolio.Personal_Portfolio.utility.MappingUtility;

@Service
public class PersonalDetailsService {
  
  @Autowired
  PersonalDetailsRepository repo;

  @Autowired
  MappingUtility map;

  public void savePD(PersonalDetailsRB rb){
    repo.save(map.mapPDRBToPD(rb));
  }

  public List<PersonalDetailsRB> getAllPersonalDetails(){
    return repo.findAll().stream()
            .map(map :: mapPDToPDResponseBody)
            .collect(Collectors.toList());
  }
}
