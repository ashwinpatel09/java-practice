package com.tap;

import lombok.Data;

@Data
public class Book {
    
	private Integer id;
	private String name;
	private Double price;
	
	private Address address;
}
