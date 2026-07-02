package com.kh.ex1;

import java.util.Scanner;

public class BankAccount {
	private Scanner sc= new Scanner(System.in);
	
	private int balance;
	
	public BankAccount(int initalBalance) {
		this.balance = initalBalance;
		
	}
	public int getBalance() {
		return getBalance();
	}
	public void withdraw(int amount)throws NotEnoughBalanceException {
		//balance = balance - amount;
		if(balance < amount) {
			throw new NotEnoughBalanceException("[출금 오류 발생] 잔액이 부족합니다."
					,balance,amount);
		}
		
		balance-= amount;
		System.out.println("출금 완료 남은 잔액: " + balance + "원");
	}


}
