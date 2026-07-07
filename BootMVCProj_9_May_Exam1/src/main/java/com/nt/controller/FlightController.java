package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.nt.model.Flight;

@Controller
public class FlightController {

	@GetMapping("/flight")
	public String displayFare(Model model) {
		Flight flight = new Flight();
		
		flight.setPassengerName("Shankar");
		flight.setFlightName("KING");
		flight.setNoOfTicket(2);
		flight.setAirfare(5000);

		double finalAmount = flight.getAirfare() + flight.getTax();

		flight.setTotalPay(finalAmount);
		
		
	
		model.addAttribute("info", flight);
		return "fare";
	}
}
