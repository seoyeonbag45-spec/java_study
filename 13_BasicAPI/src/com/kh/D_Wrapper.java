package com.kh;

public class D_Wrapper {
	/*
	 * Wrapper 클래스 : 기본 자료형을 객체화해주는 클래스
	 * * 기본자료형을 객체화 하는 이유 
	 * - 다형성 적용시키고 싶을 때
	 * - 매개변수로 기본자료형이 아닌 객체 타입만 요구될 떄
	 * - 제네릭 적용시키고 싶을 떄
	 */

	public static void main(String[] args) {
		// * 박싱(Boxing) : 기본 자료형--> Wrapper 클래스(객체화)
		int n1 = 100;
		int n2 = 200;
		
		//n1.equals(n2); => 기본자료형은 equals 불가
		
		//Wrapper 클래스로 변환
		Integer i1= Integer.valueOf(n1);// 수동
		Integer i2 = n2; //자동
		
		System.out.println(i1.toString());
		System.out.println(i2);
		//값 자체 리터럴
		
		System.out.println(i1.equals(i2));
		System.out.println(i1.compareTo(i2));
		//compareTo : 두 값을 비교하여 앞 쪽 값(i1)이 크면 1반환
		                        //뒤 쪽 값(i2)이 크면 -1반환
		                        //같으면 0 반환
		
		Integer i3 = Integer.valueOf("500");
		Integer i4 = Integer.valueOf("777");
		
		Double d1 = Double.valueOf("3.14");//"3.14" -> 3.14
        // * 언박싱(UnBoxing) : 기본 자료형 <--- Wrapper 클래스
		int n3 = i3.intValue();// 수동언박싱
		double n4 = d1.doubleValue();
		int n5 = 14; //자동
		
		
		

		
		
	}

}
