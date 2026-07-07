package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.nt.model.Bill;

@Controller
public class SupermarketController {

	@GetMapping("/customer")
	public String displayBill(Model model) {
		 Bill bill = new Bill();
		 
	        bill.setCustomerName("Chaitanya");
	        bill.setProductName("Laptop");
	        bill.setQuantity(1);
	        bill.setPrice(45000);

	        
	        double subtotal = bill.getQuantity() * bill.getPrice();

	        double gst = subtotal * 18 / 100;

	        double discount = 0;

	        if (subtotal > 5000) {
	            discount = subtotal * 10 / 100;
	        }

	        double finalBill = subtotal + gst - discount;

	        
	        bill.setSubtotal(subtotal);
	        bill.setGst(gst);
	        bill.setDiscount(discount);
	        bill.setFinalBill(finalBill);

	        
	        model.addAttribute("billdata", bill);

	        return "bill";
		
	}
}
