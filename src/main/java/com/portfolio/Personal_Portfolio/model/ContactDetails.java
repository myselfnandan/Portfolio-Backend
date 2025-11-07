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
@NoArgsConstructor
@AllArgsConstructor
public class ContactDetails {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  UUID id;

  String email;
  String number;
  String linkedIn;
  String instagram;
}
