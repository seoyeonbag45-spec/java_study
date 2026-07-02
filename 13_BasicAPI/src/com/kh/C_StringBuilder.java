package com.kh;

public class C_StringBuilder {

	public static void main(String[] args) {
		
		
		String str = "summer";
		StringBuilder sb = new StringBuilder(str);
		
		System.out.println(sb);
		System.out.println(sb.toString());
		//toString 재정의 되어있음 (저장된 값 리턴)
		
		int hash = System.identityHashCode(sb);
		System.out.println(hash);
		
		sb.append("is hot");
		sb.append("@@@@");
		
		System.out.println(sb);
		
		int hash2 = System.identityHashCode(sb);
		System.out.println(hash2);
		
	}

}
