package com.kh.method;

public class Method2 {
/*
 * * 메소드 오버로딩
 * : 하나의 클래스 내에서 같은 이름의 여러개의 메소드가 존재할 수 있는 특징
 * : 조건) 매개변수의 개수,타입.순서가 달라야 한다
 */
	public static void main(String[] args) {
int reasult1 = add(20, 7);
System.out.println("20 + 7 =" + reasult1);

double reasult2 = add(15.5, 8.8);
System.out.println("15.5 + 8.8= " + reasult2);
	}

	/**
	 * add 메소드
	 * : 두 정수의 합을 반환하는 메소드
	 * 
	 * * 전달받아야 하는 값 => ㅇ . 2개 전달받아야 한다
	 * * 결과값 => ㅇ. 1개
	 */
	public static int add(int n1, int n2) {
		return n1 + n2;
		
	}
	// public static double add(int n1, int n2) {
	// 매개변수 정보( 개수,타입. 위치)가 동일하기에 오버로딩 적용 x
	
	/**
	 * add 메소드
	 * 두 실수의 합을 반환하는 메소드
	 * @param n1 첫번째 실수형 데이터
	 * @param n2 두번째 실수형 데이터
	 */
	
	public static double add(double n1, double n2) {
		return n1 + n2;
	}
}
