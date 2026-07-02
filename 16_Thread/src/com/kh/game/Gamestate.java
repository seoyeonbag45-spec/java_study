package com.kh.game;

public class Gamestate {
	
	private final String[] words = {"thread","happy","interface","abstract","smile"};
	private int wordIndex = 0;
	
	private String targetWord = words[wordIndex++];
	
	private int remainingTime = targetWord.length();
	
	private boolean isRunning = true;
    private int score = 0;
    
    /*
     * synchronized : 멀티 스레드 환경에서 하나의 객체를 공유할 때,
     *  스레드가 한 번에 하나씩만 메소드를 사용할 수 있도록 락을 거는 방법
     *  - 동시성 제어 : 여러 스레드가 동시에 데이터를 변경하다가 망가지는 것을 방지
     *  - 가시성 보장 : 한 스레드가 특정 값을 변경했을 때, 
     *  다른 스레드에서 캐시(임시보관함)로 저장된 이전 값이 아닌
     *  실제 메모리(RAM)의 최신갑을 읽도록 강제함
     */
    
    //타이머 역할 메소드
    public synchronized void decreaseTime() {
    	if(!isRunning) {
    		return;
    	}
    	//제한시간 1 감소
    	remainingTime--;
    	
    	//게임 화면 출력
    	System.out.println("\n".repeat(3));
    	System.out.println("[점수: " + score +"]남은시간: " + remainingTime + "초");
    	System.out.println(">>제시어: " + targetWord);
    	System.out.print("입력:");
    	
    	if(remainingTime <=0) {
    		System.out.println("\n시간 초과 Game Over");
    		System.out.println("엔터 입력시 종료");
    		isRunning = false;
    	}
    }
    
    
    public synchronized void checkAnswer(String input) {
    	if(!isRunning) {
    		return;
    	}
    	
    	if(input.equals(targetWord)) {
    		System.out.println("정답");
    		score+=10;
    		
    		if(wordIndex == words.length) {
    			wordIndex = 0;
    		}
    		targetWord = words[wordIndex++];
    		remainingTime = targetWord.length();
    	}else {
    		System.out.println("오답 다시 입력하세요.");
    		System.out.print("입력:");
    		
    	
    	}
    }
    
    public synchronized boolean isGameRunning() {
    	return isRunning;
    }
    public int getScore() {
    	return score;
    	
    }
}
