package com.portfolio.Personal_Portfolio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portfolio.Personal_Portfolio.dtos.ContactDetailsRB;
import com.portfolio.Personal_Portfolio.repository.ContactDetailsRepository;
import com.portfolio.Personal_Portfolio.utility.MappingUtility;

@Service
public class ContactDetailsService {

  @Autowired
  ContactDetailsRepository repository;

  @Autowired
  MappingUtility map;

  public void saveContactDetails(ContactDetailsRB rb){
    repository.save(map.mapCDRBToCD(rb));
  }
  
  public List<ContactDetailsRB> getAllContactDetails(){
    return repository.findAll().stream()
            .map(map :: mapCDToCDResponseBody)
            .collect(Collectors.toList());
  }
}
