package com.kh.pos.model;

public class MobilePay {
	private String payVendor;
	
	public MobilePay(String name,int minAge, int transcationLimit,String payVendor) {
		
		
		super(name,minAge,transcationLimit);
		this.payVendor = payVendor;
	}
		public String toString() {
			
	}

}
