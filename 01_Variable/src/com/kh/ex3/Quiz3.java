package com.kh.ex3;

import java.util.Scanner;

public class Quiz3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char a;
		System.out.print("소문자 입력 :");
		String str = sc.nextLine();
	
		
//		a = str;
		str.length();  // 문자열 길이
		
		a = str.charAt(0); // str = "apple"; --> str.charAt(0) => 'a'
		// str="h" --> a = 'h'
		
	
		char A = (char)(a-32) ;
		
		System.out.println("소문자:"+a);
		System.out.println("대문자:"+A);
		
		
		sc.close();
	}
}
	