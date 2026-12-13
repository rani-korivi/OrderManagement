package com.flm.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flm.builder.OrderBuilder;
import com.flm.dao.OrderRepository;
import com.flm.dto.NewOrderItemRequestDTO;
import com.flm.dto.NewOrderRequestDTO;
import com.flm.dto.OrderResponseDTO;
import com.flm.model.Order;
import com.flm.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	OrderRepository orderRepository;
	
	@Override
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO) {
		
		
		Order order = OrderBuilder.buildOrderFromOrderRequestDTO(newOrderRequestDTO);
		
		List<NewOrderItemRequestDTO> orderItemsRequestDTOs = newOrderRequestDTO.getOrderItemsRequestDTOs();
		
		List<OrderItem> orderItems=order.getOrderItems();
		
		for(NewOrderItemRequestDTO i)
		
		Order savedOrder = orderRepository.save(order);
		
		return OrderBuilder.buildOrderResponseDTOFromOrder(savedOrder);
		
		
		
	}
	
	

}
