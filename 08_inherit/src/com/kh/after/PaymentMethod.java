package com.kh.after;

//공통되는 결제 정보를 관리하기 위한 클래스
public class PaymentMethod {
	private String payName;
	private int payAmount;
	
	public PaymentMethod() {
		super();
	}
	
	public String getPayname() {
		return payName;
	}
	public void setPayname(String payname) {
		this.payName = payname;
	}
	public int getPayAmount() {
		return payAmount;
	}
	public void setPayAmount(int payAmount) {
		this.payAmount = payAmount;
	}
	public void processPay() {
		System.out.println("====결제 정보====");
		System.out.println("-결제명 : "+ payName);
		System.out.println("-결제금액:"+payAmount);
	}

}
