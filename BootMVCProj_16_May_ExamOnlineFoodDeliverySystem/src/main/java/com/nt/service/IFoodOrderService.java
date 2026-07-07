package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.model.FoodOrder;
import com.nt.repository.FoodOrderRepository;

@Service
public class IFoodOrderService {

	@Autowired
	private FoodOrderRepository repo;
	
	 public FoodOrder addOrder(FoodOrder order) {

	        double total = order.getQuntity() * order.getPrice();

	        if (total >= 1000) {
	            total = total - (total * 0.10);
	        }

	        order.setTotalAmount(total);

	        return repo.save(order);
	    }
	
	public List<FoodOrder> viewOrders(){  
		return repo.findAll();
	}
	
	

	
}
