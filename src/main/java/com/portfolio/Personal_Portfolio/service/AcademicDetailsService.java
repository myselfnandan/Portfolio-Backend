package com.portfolio.Personal_Portfolio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.dtos.AcademicDetailsRB;
import com.portfolio.Personal_Portfolio.repository.AcademicDetailsRepository;
import com.portfolio.Personal_Portfolio.utility.MappingUtility;

@Service
public class AcademicDetailsService {
  @Autowired
  AcademicDetailsRepository repo;

  @Autowired
  MappingUtility map;

  public void saveAD(AcademicDetailsRB rb){
    repo.save(map.mapADRBToAD(rb));
  }

  public List<AcademicDetailsRB> getAllAcademicDetails(){
    return repo.findAll().stream()
            .map(map :: mapADToADResponseBody)
            .collect(Collectors.toList());
  }
}
