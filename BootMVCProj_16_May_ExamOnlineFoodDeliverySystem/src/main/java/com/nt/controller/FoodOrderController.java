package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.model.FoodOrder;
import com.nt.service.IFoodOrderService;

@Controller
public class FoodOrderController {

	@Autowired
	private IFoodOrderService service;
	
	 @GetMapping("/home")
	    public String home() {
	        return "home";
	    }

	    @GetMapping("/Foodform")
	    public String form() {
	        return "form";
	    }

	    @PostMapping("/send")
	    public String saveOrder(@ModelAttribute FoodOrder order) {
	        service.addOrder(order);
	        return "success";
	    }

	    @GetMapping("/retrive")
	    public String getAllOrders(Model model) {
	        List<FoodOrder> list = service.viewOrders();
	        model.addAttribute("list", list);
	        return "list";
	    }
}
