package com.example.mock.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	
	@GetMapping("/")
	public String loginPage() {
		return "login";
	}
	
	 @PostMapping("/login")
	    public String login(
	            @RequestParam String username,
	            @RequestParam String password,
	            HttpSession session,
	            Model model) {

	        if (username.equals("admin") &&
	            password.equals("admin123")) {

	            session.setAttribute("username", username);

	            return "redirect:/home";
	        }
	        model.addAttribute("error,Invalid username or password ");
			
	        return "login";

	 }
	 
	 @GetMapping("/logout")
	 public String logout(
			HttpSession session) {
		 session.invalidate();
		 
		 return "redirect:/";
	 }
	 
	 
	 
}
