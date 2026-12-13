package com.flm.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="items")
public class Item {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
	private long itemId;
     
     @Column(nullable =false, name="item_name")
	private String itemName;
	
	private String catagory;
	
	private String  brand;
	
	@Column(nullable=false)
	private double price;
	
	private int quantity;
	
	private Integer discount;
	
	private  double rating;

	@Override
	public String toString() {
		return "Item [itemId=" + itemId + ", itemName=" + itemName + ", catagory=" + catagory + ", brand=" + brand
				+ ", price=" + price + ", quantity=" + quantity + ", discount=" + discount + ", rating=" + rating + "]";
	}

	public Item(String itemName, String catagory, String brand, double price, int quantity, int discount,
			double rating) {
		super();
		this.itemName = itemName;
		this.catagory = catagory;
		this.brand = brand;
		this.price = price;
		this.quantity = quantity;
		this.discount = discount;
		this.rating = rating;
	}
	
	
	
}
