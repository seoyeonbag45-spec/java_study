package com.kh.ex1;

import java.util.Scanner;

public class Quiz3 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner (System.in);
		
		System.out.print("점수를 입력하세요(0-100) : ");
		
		
		int grade = sc.nextInt();
		// 입력받은 값(grade)이 0보다 크거나 같고, 100보다 작거나 같은가?
		//=> grade >= 0 && score <= 100
		if (grade >= 0 && grade <= 100) {
			//점수 범위에 해당될 때
		
		
		if(grade >= 90){ 
			System.out.println("A");
		} else if (grade >= 80) {
			System.out.println("B");
		} else if (grade >= 70) {
			System.out.println("C");
		} else {
			System.out.println("F");
		}
		
	} else {
		//grade 값이 0보다 작거나, 100보다 클 때..
		System.out.println("점수를 올바르게 입력해주세요.");
	}

	}
}

