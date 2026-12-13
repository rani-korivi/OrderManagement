package com.flm.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.flm.dto.NewOrderRequestDTO;
import com.flm.dto.OrderResponseDTO;
import com.flm.model.Order;

@RestController
public class OrderController {
    
	@PostMapping("/new")
	public OrderResponseDTO placeOrder(@RequestBody NewOrderRequestDTO orderRequestDTO) {
		
	}
	
}
