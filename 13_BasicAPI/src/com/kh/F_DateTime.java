package com.kh;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class F_DateTime {

	public static void main(String[] args) {
	//	test1();
		test2();

	}
	// LocalDate, LocalTime
	public static void test1() {
		// 1) LocalDate : 날짜만 관리
		LocalDate today = LocalDate.now();
		System.out.println(today);
		
		//특정일에 대한 데이터 생성 : LocalDate.od
		LocalDate date1 = LocalDate.of(2026, 6, 11);
		System.out.println(date1);
		// => Date와 달리, 연도와 월에 대해 별도 계산x
		
		// 2) LocalTime : 시간만 관리
		LocalTime now = LocalTime.now();
		System.out.println(now); 
		
		// 3) DateTimeFormatter :  형식 지정 클래스
		String pattern = "yyyy년 MM월 dd일";
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		
		//날짜 객체.format(형식지정객체)
		System.out.println( today.format(formatter));
		System.out.println(date1.format(formatter));
		
		
		
		
	}
	// LocalDateTime
	public static void test2() {
		//LocalDateTime : 날짜와 시간 통합 관리
		LocalDateTime today = LocalDateTime.now();
		System.out.println(today);
		
		// 월 정보 반환 : getMonth(), getMonthValue()
		System.out.println(today.getMonth());  //영문 월 반환
		System.out.println(today.getMonthValue()); //숫자 월 반환
		
		// 일 정보 반환 : getDayOfMonth(), getDayOfYear()
		System.out.println( today.getDayOfMonth());// 한 달 중 몇 번쨰 날인지
		System.out.println(today.getDayOfYear()); // 일 년 중 몇 번째 날인지
		
		// 올해 며칠 남았는지
		// => 윤년 today.toLocalDate().isLeapYear()
		int totalDays = today.toLocalDate().isLeapYear()? 366 : 365;
		System.out.println("올해 남은 일수 " + (totalDays - today.getDayOfYear()));
		
		// 시 정보 반환 : getHour()
		System.out.println( today.getHour()); //24시간제(처리)
		
		// 퇴근 시간까지 얼마 남았나 18시 - 현재시간
		int remindTimr = 18 - today.getHour();
		if(remindTimr > 0) {
		System.out.println("퇴근까지 남은 시간 " + (18 - today.getHour()));
		} else {
			System.out.println("퇴근");
		}
		String pattern = "yyyy-MM-dd hh:mm:ss";
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		
		System.out.println(today.format(formatter));
	}
		
		
		
		
		
	

}
