package com.portfolio.Personal_Portfolio.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AcademicDetailsRB {
  String collegeName;
  String course;
  String cgpa;
  String year;
}
