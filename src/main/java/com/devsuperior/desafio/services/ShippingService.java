package com.devsuperior.desafio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsuperior.desafio.entities.Order;

@Service
public class ShippingService {

	@Autowired
	private OrderService orderService;
	
	public double shipment(Order order) {
		if (order.getBasic() < 100.00) {
			return 20.00 + orderService.total(order);
			
		} else if (order.getBasic() <= 200.00) {
			return 12.00 + orderService.total(order);
			
		} else {
			return orderService.total(order);
		}
	}
}
