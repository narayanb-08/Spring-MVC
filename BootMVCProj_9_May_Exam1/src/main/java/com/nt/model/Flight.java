package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Flight {

	private String passengerName;
	private String flightName;
	private int noOfTicket;
	
	private double airfare;
	private double tax;
	private double totalPay;
}
