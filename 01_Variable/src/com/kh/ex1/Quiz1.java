package com.kh.ex1;

import java.util.Scanner;


public class Quiz1 {

		/*
		 * [입력 예시]
		 * 이름: 이순신
            나이: 25
            키: 176.5
		 */
		/*[출력 예시]
				====================
				이름: 이순신
				나이: 25세
				키: 176.5cm
				====================
		*/
		

public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
		
		String name =sc.nextLine();

		int age = sc.nextInt();
		double height;
		height = sc.nextDouble();
		
		
		
		System.out.println("================= ");
		System.out.println(" 이름: "+ name);
		System.out.printf("나이: %dtp\n", age);
		System.out.println("키 :" + height + "cm");
		System.out.println("================= ");
		
		sc.close();
		
	}
	 

}
