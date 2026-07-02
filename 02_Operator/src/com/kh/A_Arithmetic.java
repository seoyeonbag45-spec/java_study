package com.kh;

public class A_Arithmetic {

	public static void main(String[] args) {
		method1();
		method2();
		// TODO Auto-generated method stub

	}
public static void method1() {
	
	int n1 = 10;
	int n2 = 3;
	
	System.out.println("n1 + n2 = "+ (n1+ n2));
	System.out.println("n1 - n2 = "+ (n1- n2));
	System.out.println("n1 * n2 = "+ (n1* n2));
	System.out.println("n1 / n2 = "+ (n1/ n2));
	System.out.println("n1 % n2 = "+ (n1% n2));
 }
public static void method2() {
	int a = 5;
	int b = 10;
	
	int c = ++a + b; // c=> 16
	int d = c / a; // d=> 2
	int e = c % a; //e => 4
 	int f = e++;   // f=> 4, 
	int g = --b + d--; // g => 11
	int h = 2; 
	int i = a++ +b / (--c / f ) * (g-- - d) % ( ++e + h);
	       // i = 12
	
	// a=>7,b=>9,c=>15,d=> 1, e=>6, f=>4, g=>10, h=>2, i=>12

	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
	System.out.println(e);
	System.out.println(f);
	System.out.println(g);
	System.out.println(h);
	System.out.println(i);
	
	
	
		
}
}
