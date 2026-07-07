package com.nt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "FoodOrder")
public class FoodOrder {
	@Id
	private Long orderId;
	private String custName;
	private String itemName;
	private int quntity;
	private double price;
	private double totalAmount;
}
