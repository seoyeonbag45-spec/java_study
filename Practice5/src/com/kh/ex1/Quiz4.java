package com.kh.ex1;

import java.util.Scanner;

public class Quiz4 {

	public static void main(String[] args) {
	/*
	 *  숫자 입력 : 4
	 *  
	 *  출력)
	 *  *
	 *  **
	 *  ***
	 *  ****
	 */
		Scanner sc = new Scanner(System.in);
		System.out.print("정수입력: ");
		int num = sc.nextInt();
	
		
		for(int i = 1;i <= num;i++) { //행마다 "*"을 출력하기 위해 반복시킴
			//System.out.println("*");
			for(int j = 1;j<=i;j++) {
				System.out.print("*");
				
			}
			System.out.println();
		}
	}

}
