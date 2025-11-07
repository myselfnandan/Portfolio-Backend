package com.portfolio.Personal_Portfolio.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.portfolio.Personal_Portfolio.model.AcademicDetails;

@Repository
public interface AcademicDetailsRepository extends JpaRepository<AcademicDetails , UUID>{
  
}

