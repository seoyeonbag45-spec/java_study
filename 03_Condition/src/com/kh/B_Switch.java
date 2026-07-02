package com.kh;

import java.util.Scanner;

public class B_Switch {
	

	public static void main(String[] args) {
		//method1();
		method2();
		/*
		 * * 조건문 Switch
		 * : 동등 비교를 통해 흐름을 제어
		 * 
		 * [표현법]
		 *         switch ( 비교대상) {
		 *         case 값1: 
		 *         // 비교대상 == 값1 일 때 실행할 내용
		 *         break;
		 *         case 값2:
		 *         //비교대상 == 값2 일 때 실행할 내용
		 *         break;
		 *         ...
		 *         default:
		 *         // 모든 case에 해당하지 않을 때 실행할 내용
		 *         break;
		 *         }
		 */
	}
     public static void method1() {
    	 /* 정수를 입력 받아 아래 조건에 맞게 출력
    	  * 
    	  * 1: 빨간색
    	  * 2: 노란색
    	  * 3: 초록색
    	  * 그 외: 검은색
    	  */
	Scanner sc = new Scanner(System.in);
	
	System.out.print("1~3 사이의 정수 입력 : ");
	int num = sc.nextInt();
	
	switch (num){
	case 1: 
		System.out.println("빨간색");
		break;
	case 2:
		System.out.println("노란색");
		break;
	case 3: 
		System.out.println("초록색");
		break;
		default:
			System.out.println("검은색");
			break;
	}
	
}
public static void method2() {
	Scanner sc = new Scanner(System.in);
	//02_Operartor 프로젝트 D_Ternary 클래스의
	//    method2() 내용을 switch를 사용해보자
	
	/*
	 * 사용자에게 두 개의 정수와 + 또는 - 를 입력받아 연산 결과를 출력
	 * 단, + 또는 - 외의 문자가 입력되었을 경우 "입력이 잘못되었습니다." 출력
	 * 
	 * 입력 예시) 10 20 + 
	 * 출력 예시) 10 + 20 = 30
	 * 
	 * 입력 예시) 5 10 / 
	 * 출력 예시) 5/ 10 = 입력이 잘못되었습니다.
	 */
	
	System.out.println("다음과 같이 입력 시 연산 결과를 확인 할 수 있습니다. ");
	System.out.println("예)10 20 + => 10 + 20 = 30의 결과 확인");
	System.out.print(" : ");
	//버퍼 : 
	int n1 = sc.nextInt(); //버퍼 : 10 20 +\n, n1 = 10
	// 버퍼 : 20 =\n
	int n2 = sc.nextInt();  //버퍼 : 20 +\n, n2 = 20
	// 버퍼 : +\n
	String strOp = sc.next(); //버퍼 : +\n, strOp = +
	// 버퍼 :
	char op = strOp.charAt(0); // "+" -> '+'
		
	// -----switch를 사용하여 처리----
	//=> 비교대상 : 사용자가 입력할 기호 : op
	//   비교할 값 : '+','-'
	switch (op) {
	case '+':
		System.out.println("n1 + n2 = " + (n1 + n2));
		break;
	case '-':
		System.out.println("n1 - n2 = " + (n1 - n2));
		break;
		
		//:'*','/','%' 추가해보기
	case '*':
		System.out.println("n1 * n2 = " + (n1 * n2));
		break;
		
	case '/':
		System.out.println("n1 / n2 = " + (n1 / n2));
		break;
		
	case '%':
		System.out.println("n1 % n2 = " + (n1 % n2));
		break;
		
		
		default :
			System.out.println("입력이 잘못되었습니다.");
			break;
			
	}
	}
}
	

