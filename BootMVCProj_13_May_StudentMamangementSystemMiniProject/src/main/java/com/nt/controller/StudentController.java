package com.nt.controller;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.model.Student;
import com.nt.service.StudentService;

import jakarta.servlet.ServletRequest;

@Controller
public class StudentController {

	@Autowired
	private StudentService service;

	@GetMapping("/home")
	public String home() {
		return "home";
	}

	@GetMapping("/Studentform")
	public String form() {
		return "form";
	}

	@PostMapping("/send")
	public String postMethodName(@ModelAttribute Student student) {
		
		service.insert(student);
		
		return "success";
	}
	@GetMapping("/retrive")
	public String getAllStudent(Model model) {
		List<Student> list = service.get();
		
		 model.addAttribute("list",list);
		
		return "list";
	}
	
	@GetMapping("/getById")
	public String getStudentById() {
		return "getWithId";
	}
	@PostMapping("/findById")
	public String ViewStudentById(ServletRequest request) {
		long eId = Long.parseLong(request.getParameter("id"));
		Student stu = service.getById(eId);
		request.setAttribute("student", stu);
		return "ViewById";
	}

}
