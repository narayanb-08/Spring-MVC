package com.nt.controller;

import java.util.ArrayList;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.nt.model.Product;



@Controller
public class ProductController {

	@GetMapping("/")
	public String display(Model model) {
		List<Product> prodList=new ArrayList<>();
		Product p1=new Product("Laptop", 60000d, "HP");
		Product p2=new Product("Mouse", 600d, "Onida");
		prodList.add(p1);
		prodList.add(p2);
		model.addAttribute("productList", prodList);
		return "product";
	}
}
