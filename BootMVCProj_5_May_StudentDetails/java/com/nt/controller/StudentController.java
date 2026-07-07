package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.ui.Model;

@Controller
public class StudentController {

	@GetMapping("/")
	public String dispaly(Model model) {
		 model.addAttribute("name", "Chaitanya");
	        model.addAttribute("rollNo", "101");
	        model.addAttribute("course", "Java Full Stack");

	        return "student";
	}
	
}
