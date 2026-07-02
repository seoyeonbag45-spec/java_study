package com.kh.ex1;

import java.util.Scanner;

public class Quiz3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
				
				System.out.print("첫 번째 숫자 :");
		int n1 = sc.nextInt();
		
		System.out.print("두번째 숫자 :");
		int n2 = sc.nextInt();
		// 입력받은 두 정수가 1 이상인지 확인
		
		if(n1>= 1 && n2 >=1) {
			//n1 값와 n2 값의 대소 비교
			int max = (n1> n2) ? n1 : n2;
			int min = (n1< n2) ? n1 : n2;
			// - 초기식 : int i = min;
			// - 증감식 : i++;
			// - 조건식 : i <= max;
			
			for (int i = min; i <= max; i++) {
				System.out.print(i + " ");
			}
			
		} else {
			System.out.println("1 이상의 숫자를 입력해주세요");
		}
	}

}
