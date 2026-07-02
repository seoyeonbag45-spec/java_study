package com.kh.stock.model;

public class SmartPhone extends Device{
	private String os;
	
	public SmartPhone() {
	
	}
	public SmartPhone(String brand, String name,int price,String os) {
		
		//this.brand = brand;
		//this.name = name;
		//this.price = price;
		
		super(brand,name,price);
		
		this.os = os;
	}
	public String getInformation() {
		return "[스마트폰]" + super.getInformation() + "| OS:"+ os;
	}
}
