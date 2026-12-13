package com.flm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddItemRequestDTO {

    private String itemName;
    private String catagory;
    private String brand;
    private double price;
    private int quantity;
    private Integer discount;
    private double rating;

}