package com.kh;

import java.util.Scanner;

public class A_UncheckedException {
	/*
	 * *RuntimrException : 프로그램 실행 시 발생하는 예외들
	 *  => 대부분 예측 가능한 상황에서 발생
	 *   if문 또는 조건식을 통해 애초에 예외가 발생되지 않도록 방지 가능
	 */
	
	private Scanner sc = new Scanner(System.in);
	
	/**
	 * ArithmeticException 테스트
	 */
	public void test1() {
		System.out.print("첫번째 숫자:");
		int n1 = sc.nextInt();
		
		System.out.print("두번째 숫자:");
		int n2 = sc.nextInt();
		

		//int result = n1/n2;
		// => 두번째 숫자(n2)가 0인 경우 예외 발생 => 프로그램이 비정상 종료된다
		
		/*
		 * try{
		 *   예외가 발생되는 부분
		 *   } catch(발생될_에외클래스명 변수명){
		 *   예외가 발생되었을 때 실행할 내용
		 *   }
		 * 
		 */
		try {
			int result = n1/n2;
			System.out.println("n1/n2 = " + result);
			
		}catch (ArithmeticException e) {
			System.out.println("0으로 나눌 수 없습니다.");
			System.out.println(e.getMessage());
			//getMessage()=> 예외에 대한 설명을 문자열로 반환
			e.printStackTrace();
			//=> 예외 정보, 발생 지점을 출력해주는 메소드(반환형: void)
		}
	}
		
		/**
		 * NegativeArraySizeException,
		 * ArrayIndexOutOfBoundsexception 테스트
		 */
		public void test2() {
			System.out.print("배열 크기: ");
			int size = sc.nextInt();
			
			
			/*if(size>77) {
			int[]arr = new int[size];
			System.out.println("77번 인덱스 값: "+ arr[77]);
			
			}
		*/
	try {
		
		int[]arr = new int[size];
		System.out.println("77번 인덱스 값: "+ arr[77]);
		
        } catch(ArrayIndexOutOfBoundsException e) {
        	
        	System.out.println("[Exception] 인덱스 접근 범위를 벗어났습니다.");
        	System.out.println(e.getMessage());
       

}catch (NegativeArraySizeException e) {
	System.out.println("[Exception] 배열 크기는 음수로 지정할 수 없습니다.");
	System.out.println("입력한 크기 : "+ e.getMessage());
}
		}
		/**
		 * catch 블록에 사용할 에외가 상속 관계일 때 테스트
		 */
		public void test3() {
			System.out.print("배열 크기: ");
			int size = sc.nextInt();
			
			try {
			
			int[]arr = new int[size];
			System.out.println("77번 인덱스 값: "+ arr[77]);
			
		} catch (NegativeArraySizeException e) {
		}catch (RuntimeException e) {
			System.out.println("[Exceprion] 배열 크기가 음수이거나, 실행 중 어떠한 에러 발생했다...");
			e.printStackTrace();
			
		}
			//=>여러 개의 catch 블록으로 에외처리 시
			// 해당 예외 클래스 간으 상속 관계가 있을 경우, 부모 타입보다 자식 타입이 먼저 (위쪽) 작성되어야 함
		}
}
