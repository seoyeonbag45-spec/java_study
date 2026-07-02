package com.kh;

public class GuGu {
	// TODO: 구구단 : 2단 ~ 9단 모두 출력 프로그램 
	//    => 중첩....!
	public static void main(String[] args) {	
	
		for(int i = 2 ; i <=9; i++) {
			
			  for (int j = 1; j <= 9; j++) {
				   int reasult = i * j;
//				   System.out.printf("%d x %d = %d\n",i, j, reasult);
				   System.out.println(i + " x " + j + " = " + reasult);
			   }
			  
		}
		
		
		
	}
}
