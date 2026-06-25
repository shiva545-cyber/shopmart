package com.tka.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class shopmeateController {
	
	
 @GetMapping("/")
   public String getIndexPage(){
   return "index";
 }

 @GetMapping("/home-page")
 public String getHomePage(){
 return "home";
}
 
 @GetMapping("/login-page")
 public String getLoginPage(){
 return "login";
 }

 @GetMapping("/register-page")
 public String getRegisterPage(){
 return "register";
}
 
 
}
