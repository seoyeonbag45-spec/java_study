package com.kh;

import java.io.File;
import java.io.IOException;

public class A_File {

	public static void main(String[] args) {
		method2();
	}
	/**
	 * sample 폴더를 생성하고, myDiary.txt파일 생성하기
	 * => sample/ myDiary.txt 생성하기
	 */
	public static void method2() {
	File folder = new File("sample");
	if(!folder.exists()) {
		folder.mkdir();
	}
	
	try {
			File file = new File("sample\\myDiary.txt");
			if(!file.exists()) {
				file.createNewFile();
			}
			System.out.println("파일명 : "+ file.getName());
			System.out.println("파일결로 : "+ file.getAbsolutePath());
			System.out.println("파일용량 : "+ file.length());
			System.out.println("파일상위폴더 : "+ file.getParent());
			
	} catch(IOException e) {
		e.printStackTrace();
	}
	
	}
	
	
		public static void method1() {
		File f1 = new File("test1.txt");
		
		File f2 = new File("D:\\test2.txt");
		
		File f3 = new File("D:\\test3.txt");
		
		
		File f4_folder = new File("D:\\temp");
		File f4 = new File("D:\\temp\\tewt4.txt");
		
		File f5 = new File("text5.txt");
		
		try {
		f1.createNewFile();
		// => 프로젝트 최상위 경로에 해당 파일 생성
		f2.createNewFile();
		// => 존재하는 파일의 경우 따로 처리하는 내용 없음
		f3.createNewFile();
		// => 특정 결로 (지정한 경로)에 파일 생성
		//f4.createNewFile();
		// => 존재하지 않는 경로에 파일을 생성하려고 하는 경우 에외 발생
		// --> 폴더 먼저 생서하고, 그 다음에 파일 생성
		
		//* 폴더 생성 : mkdir / mkdirs
		f4_folder.mkdir();
		f4.createNewFile();
		
		//* 파일이 존재하는 지 확인 : exists():boolean
		System.out.println("test1.txt가 존재하는가?"+ f1.exists());
		System.out.println("test5.txt가 존재하는가?"+ f5.exists());
		
		//* 파일인지 확인 : isFile(): boolean
		System.out.println("f4는 파일인가?"+ f4.isFile());
		//System.out.println("f4는 파일인가?"+ f4.isFolder());
				
		
	} catch(IOException e) {
		e.printStackTrace();
	}
	}

}
