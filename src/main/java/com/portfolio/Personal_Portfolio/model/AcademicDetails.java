package com.portfolio.Personal_Portfolio.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "academic_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AcademicDetails {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  UUID id;

  String collegeName;
  String course;
  String cgpa;
  String year;
  
}
