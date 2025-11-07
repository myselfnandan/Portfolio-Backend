package com.portfolio.Personal_Portfolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.portfolio.Personal_Portfolio.model.User;
import com.portfolio.Personal_Portfolio.repository.UserRepository;

import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;

@Slf4j //to log the error
@Service
public class MailService {

  @Autowired
  JavaMailSender javaMailSender;

  @Autowired
  TemplateEngine templateEngine;

  @Autowired
  UserRepository userRepository;

  public void sendThankingMailToVisitor(User user){
    Context context = new Context();
    context.setVariable("name", user.getName());
    context.setVariable("fromName", "Nandan R");
    context.setVariable("year", "2025");

    String htmlCode = templateEngine.process("thanking-mail", context);

    //now set the html templete as mail body : we use mime message

    MimeMessage mimeMessage = javaMailSender.createMimeMessage();
    MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);

    try{
      mimeMessageHelper.setText(htmlCode, true);
      mimeMessageHelper.setTo(user.getEmail());
      mimeMessageHelper.setSubject("Thanking Mail");
      javaMailSender.send(mimeMessage);
    }catch(Exception error){
      log.error(error.getMessage());
    }
    
  }
  
}