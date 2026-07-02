package com.kh.ex1.run;

import com.kh.ex1.model.vo.Audio;
import com.kh.ex1.model.vo.RemoteContro;
import com.kh.ex1.model.vo.Television;

public class Run {

	public static void main(String[] args) {
		
		RemoteContro p1 = new Television(0);
		RemoteContro p2 = new Audio();
		
		
	//	p1.trunOn();
		//p1.setVolume(7);
		
		RemoteContro[] remote = new RemoteContro[2];
		remote[0] = new Television(0);
		remote[1] = new Audio();
		
		for(RemoteContro rc : remote) {
			rc.turnOn();
			
			if(rc instanceof Television){
				rc.setVolumn(7);
				
			}else if (rc instanceof Audio) {
				rc.setVolumn(5);
			}
			rc.turnOff();
			
		}
		
		
	}

}
