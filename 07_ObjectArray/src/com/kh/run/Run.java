package com.kh.run;

import java.util.Scanner;

public class Run {
	/*
	 * * 객체 배열 : 여러 개의 객체를 저장하여 관리하는 구조
	 * !! 주의 !!
	 * : 배열을 생성(new 클래스명[크기])한다고 해서 실제 객체를 생성하는 것이 아니라 
	 * 객체의 주소를 담을 수 잇는 참조 변수만 만들어짐! (기본값: null)
	 * 
	 * -선언 : 클래스명[] 변수명;
	 * -할당(생성) : 변수명= new 클래스명[배열크기];
	 * 
	 * - 값 대입(객체 생성)
	 *   변수명[인덱스] = new 생성자; // 생성자 -> 클래스명();
	 * - 초기화
	 *    변수명 = {new 생성자, new 생성자,...};
	 */

	public static void main(String[] args) {
		// 크기가 3인 정수형 배열 선언 및 할당
		int[] arr = new int[3]; //[0,0,0]
		
		//[1,2,3]
		arr[0] = 1; arr[1] = 2; arr[2]= 3;
		for(int i =0; i < arr.length; i++) {
			arr[i] = i + 1;
		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println("-------------");
		// * 학생 정보를 담을 객체 배열 선언 및 할당
		// - 학생 클래스(Student)
		// --------------------
		//- name : String
		// - age : int
		// - score : double
		// --------------------
		// + Student()
		// + Student(name: String, age: int, score:double)
		// + getter/setter
		// + printInfo():void
		
		Student s1 = new Student();
		Student[] sArr = new Student[3];
		
		//* 배열의 각 위치에 학생 정보를 저장(대입)
		sArr[0] = new Student("임수진",20,80.5);
		sArr[1] = new Student("박한솔",20,95.4);
		sArr[2] = new Student("박이안",20,99.4);
		
		
		
		//*두번째 학생 정보 출력
		//1)배열에서 몇번째 위치의 값으로 접근할 것인지 => 1번 인덱스 사용
		//2)학생 정보 출력 기능(메소드)가 있는지? 없으면 getter메소드 활용 =>printInfo()
		
		sArr[1].printInfo();
		
		sArr.printInfo();
		
		sArr[2]= null;
		
	//
		sArr[2].printInfo();
		
		
		
		System.out.println("-----------------");
		
		Scanner sc = new Scanner(System.in);
		
		Student[] sArr2 = new Student[2];
		
		// * 반복문을 사용하여 입력 받은 값을 배열에 저장
		for(int i=0; i < sArr2.length; i++) {
		
			System.out.print("* 이름 : ");
			String name = sc.next();
			
			System.out.print("*나이 : ");
			int age = sc.nextInt();
			
			System.out.print("*점수 :");
			double score = sc. nextDouble();
			
			
			sArr2[i] = new Student(name,age,score);
			
		}
		System.out.println("===학생 정보===");
		for(Student s : sArr2) {
		s.printInfo();
		}
		
		
	}

}
