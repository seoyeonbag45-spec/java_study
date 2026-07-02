package com.kh.before;

public class CreditCardPay {
	
	private String payName;
	private int payAmount;
	private String cardNumber;
	private int installment;
	
	public CreditCardPay(String payName,int payAmount,
			String cardNumber,int installment) {

}

	public String getPayName() {
		return payName;
	}

	public void setPayName(String payName) {
		this.payName = payName;
	}

	public int getPayAmount() {
		return payAmount;
	}

	public void setPayAmount(int payAmount) {
		this.payAmount = payAmount;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public int getInstallment() {
		return installment;
	}

	public void setInstallment(int installment) {
		this.installment = installment;
	}
	}
	
