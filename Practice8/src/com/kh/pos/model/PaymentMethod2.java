package com.kh.pos.model;

public class PaymentMethod2 {
	protected String name;
	protected int minAge;
	protected int transactionLimit;
	
	public PaymentMethod2() {
		
	}
	public PaymentMethod2(String name,int minAge, int transactionLimitint) {
				this.name = name;
				this.minAge = minAge;
				this.transactionLimit=transactionLimitint;

	
	}
}
