package com.kh.pos.model;

public class Customer {
	private String name;
	private int age;
	private int points;
	/**
	 * @param name
	 * @param age
	 */
	public Customer(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getPoints() {
		return points;
	}
	public void setPoints(int points) {
		this.points = points;
	}
	@Override
	public String toString() {
		return "Customer [name=" + name + ", age=" + age + ", points=" + points + "]";
	}
	
	

}
