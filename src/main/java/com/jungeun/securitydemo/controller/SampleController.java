package com.jungeun.securitydemo.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Log4j2
public class SampleController {

  @GetMapping("/")
  public String home(){
    return "home";
  }

//  @GetMapping("/user/login")
//  public void login(){
//  }

  @GetMapping("/home")
  public String all(){
    return "home";
  }

  @GetMapping("/member/")
  public String exMember(){
    return "member";
  }

  @GetMapping("/admin")
  public String exAdmin(){
    return "admin";
  }

}
