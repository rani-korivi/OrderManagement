package com.flm.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemResponseDTO {

	private long itemId;
	
	private String itemName;
	
	private String catagory;
	
     private String  brand;
	
	private double price;
	
	private int quantity;
	
	private Integer discount;
	
	private double rating;
	
	
}
