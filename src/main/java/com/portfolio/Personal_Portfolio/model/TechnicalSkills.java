package com.portfolio.Personal_Portfolio.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TechnicalSkills {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  UUID id;

  String skill1;
  String skill2;
  String skill3;
  String skill4;
  String skill5;
}
