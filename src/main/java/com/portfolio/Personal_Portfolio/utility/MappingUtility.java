package com.portfolio.Personal_Portfolio.utility;

import org.springframework.stereotype.Component;

import com.portfolio.Personal_Portfolio.dtos.AcademicDetailsRB;
import com.portfolio.Personal_Portfolio.dtos.ContactDetailsRB;
import com.portfolio.Personal_Portfolio.dtos.PersonalDetailsRB;
import com.portfolio.Personal_Portfolio.dtos.ProjectRB;
import com.portfolio.Personal_Portfolio.dtos.TechnicalSkillsRB;
import com.portfolio.Personal_Portfolio.dtos.UserRB;
import com.portfolio.Personal_Portfolio.dtos.VisitorRB;
import com.portfolio.Personal_Portfolio.enums.UserType;
import com.portfolio.Personal_Portfolio.model.AcademicDetails;
import com.portfolio.Personal_Portfolio.model.ContactDetails;
import com.portfolio.Personal_Portfolio.model.PersonalDetails;
import com.portfolio.Personal_Portfolio.model.Projects;
import com.portfolio.Personal_Portfolio.model.TechnicalSkills;
import com.portfolio.Personal_Portfolio.model.User;


@Component
public class MappingUtility {
  public User mapAdminToUser(UserRB userRB){
    User user = new User();
    user.setName(userRB.getName());
    user.setEmail(userRB.getEmail());
    user.setPassword(userRB.getPassword());
    user.setUserType(UserType.ADMIN.toString());
    return user;
  }

  public User mapVisitorRBToUser(VisitorRB visitorRB){
    User user = new User();
    user.setUserType(UserType.VISITOR.toString());
    user.setEmail(visitorRB.getEmail());
    user.setName(visitorRB.getName());
    user.setPassword(visitorRB.getPassword());
    return user;
  }

  public PersonalDetails mapPDRBToPD(PersonalDetailsRB rb){
    PersonalDetails pd = new PersonalDetails();
    pd.setName(rb.getName());
    pd.setDob(rb.getDob());
    pd.setTagline(rb.getTagline());
    return pd;
  }

  public ContactDetails mapCDRBToCD(ContactDetailsRB rb){
    ContactDetails cd = new ContactDetails();
    cd.setEmail(rb.getEmail());
    cd.setNumber(rb.getNumber());
    cd.setInstagram(rb.getInstagram());
    cd.setLinkedIn(rb.getLinkedIn());
    return cd;
  }

  public AcademicDetails mapADRBToAD(AcademicDetailsRB rb){
    AcademicDetails ad = new AcademicDetails();
    ad.setCgpa(rb.getCgpa());
    ad.setCollegeName(rb.getCollegeName());
    ad.setCourse(rb.getCourse());
    ad.setYear(rb.getYear());
    return ad;
  }

  public TechnicalSkills mapTSRBToTS(TechnicalSkillsRB rb){
    TechnicalSkills ts = new TechnicalSkills();
    ts.setSkill1(rb.getSkill1());
    ts.setSkill2(rb.getSkill2());
    ts.setSkill3(rb.getSkill3());
    ts.setSkill4(rb.getSkill4());
    ts.setSkill5(rb.getSkill5());
    return ts;
  }

  public Projects mapPRBToProjects(ProjectRB rb){
    Projects project = new Projects();
    project.setName(rb.getName());
    project.setResponsibilities(rb.getResponsibilities());
    project.setSummary(rb.getSummary());
    project.setTechStack(rb.getTechStack());
    return project;
  }

  //Response Bodies
  public PersonalDetailsRB mapPDToPDResponseBody(PersonalDetails pd) {
        PersonalDetailsRB rb = new PersonalDetailsRB();
        rb.setName(pd.getName());
        rb.setDob(pd.getDob());
        rb.setTagline(pd.getTagline());
        return rb;
    }

    public AcademicDetailsRB mapADToADResponseBody(AcademicDetails ad) {
      AcademicDetailsRB rb = new AcademicDetailsRB();
      rb.setCgpa(ad.getCgpa());
      rb.setCollegeName(ad.getCollegeName());
      rb.setCourse(ad.getCourse());
      rb.setYear(ad.getYear());
      return rb;
    }

    public ContactDetailsRB mapCDToCDResponseBody(ContactDetails cd) {
        ContactDetailsRB rb = new ContactDetailsRB();
        rb.setEmail(cd.getEmail());
        rb.setInstagram(cd.getInstagram());
        rb.setLinkedIn(cd.getLinkedIn());
        rb.setNumber(cd.getNumber());
        return rb;
    }

    public ProjectRB mapProjectToProjectResponseBody(Projects projects) {
        ProjectRB rb = new ProjectRB();
        rb.setName(projects.getName());
        rb.setResponsibilities(projects.getResponsibilities());
        rb.setSummary(projects.getSummary());
        rb.setTechStack(projects.getTechStack());
        return rb;
    }

    public TechnicalSkillsRB mapTSToTSResponseBody(TechnicalSkills technicalSkills) {
        TechnicalSkillsRB rb = new TechnicalSkillsRB();
        rb.setSkill1(technicalSkills.getSkill1());
        rb.setSkill2(technicalSkills.getSkill2());
        rb.setSkill3(technicalSkills.getSkill3());
        rb.setSkill4(technicalSkills.getSkill4());
        rb.setSkill5(technicalSkills.getSkill5());
        return rb;
    }
}
