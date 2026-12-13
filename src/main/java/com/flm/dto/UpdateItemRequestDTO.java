package com.flm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UpdateItemRequestDTO {
	
   private String itemName;
	
	private String catagory;
	
     private String  brand;
	
	private double price;
	
	private int quantity;
	
	private Integer discount;
	
	private double rating;
}
