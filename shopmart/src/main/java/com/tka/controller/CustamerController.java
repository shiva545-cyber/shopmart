package com.tka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.tka.model.Customer;

@Controller
public class CustamerController {

	@Autowired
	CustomerService customerService;
	
	@PostMapping("/register-customer")
	public String addCustomer(@ModelAttribute Customer customer) {
		System.err.println("customer>>"+ customer);
		customerService.addCustomer( customer);
		return "login";
	}


	@PostMapping("/verify-login")
	public String verifyLoginCred( String username, String password,Model model) {
		System.err.println("password"+ password);
		System.err.println("password"+ password);
		
		boolean isUser = customerService.verifyLoginCred(username, password);
		
		if(isUser) {
			model.addAttribute("msg", "User logged in successful");
			return "home";
		}
		model.addAttribute("msg", "User logged in FAILED");

		return "login";
	}


}
