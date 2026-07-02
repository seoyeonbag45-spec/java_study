package com.kh.ex1; 

import java.util.Scanner;

public class Quiz1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);

int [] arr =new int[5];

/*System.out.print("1번 학생 점수 입력 : ");
arr[0] = sc.nextInt();
*/
for(int i=0; i<arr.length;i++) {
	System.out.print(i+1 + "번 학생 점수 입력 :");
	arr[i] = sc.nextInt();
}
int total = 0;
for(int i=0; i< arr.length; i++) {
	total += arr[i];
	
	double avg = (double)total / arr.length;
System.out.println("종합 : " + total + "점");
System.out.println("평균 : " + avg + "점");
}
}
}