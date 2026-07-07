package com.nt.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.nt.model.Employee;

@Controller
public class EmployeeController {

	@GetMapping("/")
	public String display(Map<String, Object> map) {
		Employee employee = new Employee("John", 101L, "IT", 2000.0);
		map.put("emp", employee);
		return "employee";
	}
}
