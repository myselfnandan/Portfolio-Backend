package com.portfolio.Personal_Portfolio.dtos;

import com.portfolio.Personal_Portfolio.model.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignInResponseBody {
  String token;
  User user;
}
