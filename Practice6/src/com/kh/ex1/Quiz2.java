package com.kh.ex1;

import java.util.Scanner;

public class Quiz2 {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

String[]fruits = {"사과", "딸기", "바나나", "키위", "복숭아"};

System.out.print("찾을 과일 이름을 입력하세요 : ");
String fName = sc.nextLine();


int fIndex = -1;

for(int i=0; i<fruits.length; i++) {
	boolean isEquals = fruits[i].equals(fName);
	
	if(isEquals) {
		fIndex = i; 
		break;
	}
}
if(fIndex > -1) {
	System.out.println(fName + "은 배열의" + fIndex + "빈 인덱스에 있습니다");
}else {
	System.out.println("찾을 과일이 없습니다");
}
	}

}
