package com.kh.ex1.model.vo;

public class Television implements RemoteContro{
	
	private int volume;
	public Television(int volumn) {
		this.volume = volumn;
	}

	@Override
	public void turnOn() {
		System.out.println("TV를 켭니다.");
		
	}

	@Override
	public void turnOff() {
	    System.out.println("TV를 끕니다.");
		
	}

	@Override
	public void setVolumn(int volumn) {
		
		// TODO Auto-generated method stub
		if(volume >= 0 && volume <= 10) {
			this.volume = volume;
			System.out.println("TV 볼륨을 " + volume + "로 조절합니다.");
	}else {
		System.out.println("TV 볼륨 범위에 해당되지 않습니다. 조절할 수 없습니다.");
	}
	}

	
	
		
	}
	

