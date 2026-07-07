package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bill {

	    private String customerName;
	    private String productName;
	    private int quantity;
	    private double price;

	    private double subtotal;
	    private double gst;
	    private double discount;
	    private double finalBill;
}
