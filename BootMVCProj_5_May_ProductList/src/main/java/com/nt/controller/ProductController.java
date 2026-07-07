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
	public String displayList(Model model) {
		Product p1 = new Product(7887L,"Laptop", 50000.0);
		Product p2 = new Product(7888L,"Mouse", 500.0);
		Product p3 = new Product(7889L,"Keyboard", 1000.0);
		
		List<Product> map= new ArrayList<Product>();
		map.add( p1);
		map.add( p2);
		map.add(p3);
		
		model.addAttribute("pmap", map);
		
		return "product";
	}
}
