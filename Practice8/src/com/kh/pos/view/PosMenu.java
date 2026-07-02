package com.kh.pos.view;

import java.util.Scanner;

import com.kh.pos.controller.PosController;
import com.kh.pos.model.Customer;

public class PosMenu {
	private PosController pc = new PosController();
	private Scanner sc = new Scanner(System.in);
	
	public void mainMenu(){
	
	System.out.println("----자가 쇼핑 POS 등록----");
	System.out.print("고객 이름 입력: ");
	String name = sc.next();
	System.out.print("고객 나이 입력 : ");
	int age = sc.nextInt();
	
	while(true) {
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		
		int menu = sc.nextInt();
		
		switch(menu) {
		case 1: 
			Customer customer = pc.getCustomerInfo();
			System.out.println(customer.toString());
			break;
		case 2:
			break;
		case 3:
			break;
		case 4:
			break;
		case 9:
			//break;
			return;
		default:
			System.out.println("존재하지 않는 메뉴입니다.");
			break;
		}
	}
		
	}
	
	
public void printAllmethod() {
		
	}
public void checkout() {
	System.out.print("이용할 결제 수단 번호 선택");
	int index = sc.nextInt();
	
	int result = pc.processPayment(index);
	if(result == 0) {
		System.out.println("[결과] 결제 성공!");
	} else if(result == 1) {
		System.out.println("[결과] 제한 연령 미달이거나, 모바일 페이 추가 보안 가이드(제한나이 +3세) 기준 미달로 승인이 거절되었습니다.");
	}	else if (result ==2) {
			System.out.println("[결과]결제 성공 캐시백 제휴카드로 확인되어 멤버십 포인트 500점이 특별 적립되었습니다.");
	}else {
			System.out.println("[시스템 오류] 관리자에게 문의하세여.");
		}
	//switch (result) {
	//case 0:
		//System.out.println("[결과] 결제 성공");
		//break;
	//case 1:
		//System.out.println("[결과] 제한 연령 미달이거나, 모바일 페이 추가 보안 가이드(제한나이 +3세) 기준 미달로 승인이 거절되었습니다.");
	
//	case 2:	
	//	System.out.println("[결과]결제 성공 캐시백 제휴카드로 확인되어 멤버십 포인트 500점이 특별 적립되었습니다.");
		//break;
		}
		
		

}
