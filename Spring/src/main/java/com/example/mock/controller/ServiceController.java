package com.example.mock.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.mock.model.ServiceRequest;
import com.example.mock.repository.ServiceRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class ServiceController {
	
	private final ServiceRepository repo;
	
	public ServiceController(ServiceRepository repo) {
		this.repo = repo; 
	}
	
	@GetMapping("/home")
	public String home(HttpSession session) {
		if(session.getAttribute("username") == null) {
			return "redirect:/";
		}
		return "home";
	}
	
	@GetMapping("/addService")
	public String addService(Model model, HttpSession session) {
		if(session.getAttribute("username") == null) {
			return "redirect:/";
		}
		
		ServiceRequest service = new ServiceRequest();
		service.setRequestDate(LocalDate.now());
		
		model.addAttribute("serviceRequest", service);
		return "addService";
	}
	
	@PostMapping("/saveService")
	public String saveService(@ModelAttribute ServiceRequest service, HttpSession session) {
		if(session.getAttribute("username") == null) {
			return "redirect:/";
		}
		repo.save(service);
		
		return "redirect:/viewService";
	}
	
	@GetMapping("/viewService")
	public String viewService(Model model, HttpSession session) {
		if(session.getAttribute("username") == null) {
			return "redirect:/";
		}
		model.addAttribute("services", repo.findAll());
		return "viewService";
	}
	
	 @PostMapping("/deleteService/{id}")
	    public String deleteService(
	            @PathVariable Long id,
	            HttpSession session) {

	        if (session.getAttribute("username") == null) {
	            return "redirect:/";
	        }

	        repo.deleteById(id);

	        return "redirect:/viewService?deleted";
	    }

	
}
