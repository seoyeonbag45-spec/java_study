package com.kh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;


public class C_FileStream {

	public static void main(String[] args) {
	//fileSave();
		fileRead();
	
	
	//파일 출력 : 프로그램 -> 파일
	//public static void fileSave() {
		// * 기반 스트림 : fileWriter. 파일을 직접적으로 연결하여 2바이트씩 출력하는 스트림
		// * 보조 스트림 : BufferedWriter . 속도 향상을 도와주는 보조 스트림
		
		//System.out.println(" **** fileSave ****");
		/*
		BufferedWriter bw = null;
		try {
		// 1. 기반 스트림 생성
		FileWriter fw = new FileWriter("file1.txt");
		
		// 2. 보조 스트림 생성
	    bw = new BufferedWriter(fw);
		
		// 3. 파일에 데이터 쓰기(풀력)
		bw.write("파일에 데이터 쓰기");
		bw.write("ㅇㅇㅇ");
		
		bw.newLine(); //줄바꿈 처리
		
		bw.write("즐거운 금요일");
		
		bw.flush();
		
		bw.close();
		
	
	}catch(IOException e) {
		e.printStackTrace();
	}finally {
		try {
			if(bw != null) {	
			
			bw.close();
			}
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	}
}*/ 
		
		try(FileWriter fw = new FileWriter("file1.txt");
			BufferedWriter bw = new BufferedWriter(fw)) {
			
			bw.write("ㅇㅇㅇ");
			
			bw.newLine(); 
			
			bw.write("즐거운 금요일");
			
			bw.flush();
			
			//bw.close();
			
		
		}catch(IOException e) {
			e.printStackTrace();
			
			
			
		}
	}
	
	public static void fileRead() {
		
		//* 기반 스트림: FIleReader
		//* 보조 스트림: BufferedReader 한 줄씩 데이터 읽도록 도와줌
		
		System.out.println("****fileread****");
		BufferedWriter bw = null;
		
		try(FileReader fr = new FileReader("file.txt");
			BufferedReader br = new BufferedReader(fr)){
			
			//*파일 내용 읽어오기
			System.out.println(br.readLine());
			System.out.println(br.readLine());
			System.out.println(br.readLine());
			
		} catch(IOException e) {
			e.printStackTrace();
		}
		
	}
		
	



	
	
/*	public static void filesave() {
		
		public static void fileRead() {
			
			public static void objectSave() {
				
				person p1 = new person("ㅇㅇㅇ",20,180);
				person p2 = new person("ㅇㅇㄷ",20,140);
				person p3 = new person("ㅇㅇㄱ",20,150);
				
				try(ObjectOutputstream oos = new ObjectOutputStram(
						new FileOutputStream("file2.txt")) {
					
					oos.writeObject(p1);
					oos.writeObject(p2);
					oos.writeObject(p3);
					
					
				}catch(IOException e) {
					e.printStackTrace();
				}
				
			}
		}
	}
}*/
	
	public static void objectRead() {
		try(ObjectInputStream ois = new ObjectInputStream(
				new FileInputStream ("file2.txt")
				)){
			System.out.println( ois.readObject());
			
			
		}catch (EOFException e) {
			System.out.println("데이터 로드 완료");
			
			
		} catch(IOException | ClassNOtFoundException e) {
			e.printStackTrace();
		}
	}
}

	
	
	/*	}catch(IOException e) {
			e.printStackTrace();
		}
				
	}
	*/


	
	
	
	
	
	
	
	
	
	
	
	
	

		
