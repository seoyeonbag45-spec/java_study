package com.kh.menu;

public class Run {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Drink[]menu = new Drink[2];
		
		menu[0] = new Americano("아메리카노",2000);
				menu[1]= new Latte("라떼", 3000);
				
				System.out.println("====Mt cafe====");
				for(int i=0; i<menu.length;i++) {
					String name = menu[i].getName();
					int price = menu[i].getPrice();
					
					System.out.printf("[%s] 가격 {%, args)
				}

	}

}
