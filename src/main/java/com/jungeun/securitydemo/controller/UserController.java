package com.jungeun.securitydemo.controller;

import com.jungeun.securitydemo.domain.User;
import com.jungeun.securitydemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Log4j2
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
  public final UserRepository userRepository;
  private final BCryptPasswordEncoder bCryptPasswordEncoder;

  @GetMapping("/join")
  public void join(){
  }

  @PostMapping("/register")
  public String register(User user){
    String encodedPassword = bCryptPasswordEncoder.encode(user.getPassword());
    user.setPassword(encodedPassword);
    user.setRole("USER");
    userRepository.save(user);
    return "redirect:/user/login";
  }

  @GetMapping("/login")
  public void login(){
  }

}
