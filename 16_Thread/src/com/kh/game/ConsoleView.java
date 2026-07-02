package com.kh.game;

import java.util.Scanner;

public class ConsoleView {

	public static void main(String[] args) {
		Gamestate state = new Gamestate();
		
		System.out.println("CONSOLE START GAME");
		System.out.println("제한 시간 내 입력");
		System.out.println("==============");
		
		
		Thread t1 = new Thread( ()-> {
			
		while(state.isGameRunning()) {
		try {
			Thread.sleep(1000);
			state.decreaseTime();
			
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
			
		}
	
		});
		t1.start();
		Scanner sc = new Scanner(System.in);
		
		while(state.isGameRunning()) {
			String input = sc.nextLine();
			state.checkAnswer(input);
		}
		System.out.println("===GAME OVER===");
		System.out.println("획등한 총 점수: ");
		
	}
}
	


