package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nt.model.Student;

@Controller
public class StudentController {

	@GetMapping("/student")
	public String display() {
		return "admission_form";
	}

	@PostMapping("/submitform")
	public String post(@RequestParam(name = "name") String name, @RequestParam(name = "rollNo") int rollNo,
			@RequestParam(name = "mark1") int mark1, @RequestParam(name = "mark2") int mark2,
			@RequestParam(name = "mark3") int mark3, Model model) {

		int total = mark1 + mark2 + mark3;
		int per = total / 3;

		char grade = ' ';
		if (per >= 80) {
			grade = 'A';
		} else if (per >= 50) {
			grade = 'B';
		} else if (per >= 45 && per <= 50) {
			grade = 'C';
		} else
			grade = 'F';

		Student s1 = new Student(name, rollNo, mark1, mark2, mark3);

		model.addAttribute("s", s1);
		model.addAttribute("grade", grade);
	model.addAttribute("total", total);
		model.addAttribute("percentage",per);

		return "admission_success";
	}
}
