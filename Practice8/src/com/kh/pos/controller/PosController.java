package com.kh.pos.controller;

import com.kh.pos.model.Customer;
import com.kh.pos.model.PaymentMethod;

public class PosController {
	private Customer customer;
	private PaymentMethod[] paymentList;
	
	public PosController() {
		paymentList = new PaymentMethod[4];
		
		paymentList[0] = new MobilePay("네이버페이",12,100000,"NAVER");
		paymentList[1] = new MobilePay("토스페이",14,200000,"Toss");
		paymentList[2] = new CardPayment("국민 나라사랑카드",12,500000,true);
		paymentList[3] = new CardPayment("신한 체크카드",8,300000,false);
	}
	public void insertCustomer(Customer c) {
		
	}
	public Customer getCustomerInfo() {
		return null;
	}
	public PaymentMethod[] seleAllmethods() {
		return null;
	}
	public PaymentMethod[] searchMethod(String Keyword) {
		PaymentMethod[] reasult = new PaymentMethod[paymentList.length];
		int index = 0;
		
		for(PaymentMethod method : paymentList) {
			String methodName = method.getName();
			
			if(methodName.contains(keyword)) {
				result[index++]= method; 
			}
		}
		return result;
	}
	public int processPayment(int index) {
	PaymentMethod method = paymentList[index];
	
	int customerage = customer.getAge();
	int methodMinAge = method.getMinAge();
	
	if (method instanceof MobilePay && customerAge <= methodMinAge + 3) {
		return 1;
	}
	
	if(customerAge<= methodMinAge) {
		return 1;
		
		if(method instanceof CardPayment&&((CardPayment)method).isHasCashback()) {
			int currPoint = customer.getPoints();
			customer.setPoints(currPoint + 500) ;
			
			return2;
			
		}
		
		
		
		
	}
		
	}

}
