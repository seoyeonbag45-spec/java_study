package com.kh.ex1.model.vo;

public class Product {
	private String ProductName;
	private int price;
	private String brand;
	
	public Product() {
		
	}
	public String getProductName() {
		return null;
	}
	public void setProductName(String ProductName) {
		this.ProductName = ProductName;
		
	}
	// price getter -> 해당 필드 값을 반환하는 메소드
	public int getPrice() {
		return this.price;
	}
	//price setter -> 해당 필드에 전달받은 값을 저장하는 메소드
	public void setPrice(int price) {
		this.price = price;
	}
	public String gerBrand() {
		return this.brand;
	
	}
	public void setBrand(String brand) {
		this.brand = brand;
		
	}
	public void information () {
		System.out.println(this.ProductName +" / " + this.price + "/" + this.brand);
		//System.out.printf("%s/ %d/ %s\n", this.productName, this.price, this.brand);
	}
	}

