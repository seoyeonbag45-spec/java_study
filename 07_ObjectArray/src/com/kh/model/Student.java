package com.kh.model;

//* 학생 정보를 담을 객체 배열 선언 및 할당
		// - 학생 클래스(Student)
		// --------------------
		//- name : String
		// - age : int
		// - score : double
		// --------------------
		// + Student()
		// + Student(name: String, age;int, score:double)
		// + getter/setter
		// + printInfo():void

public class Student {
    private String name;
    private int age;
    private double score;
    
    public Student() {
    	
    }
    public Student(String name,int age,double score) {
    	this.name = name;
    	this.age = age;
    	this.score = score;
    }
    
    
    // name필드의 getter 메소드
    public String getName() {
    return name;	
    }
    //name 필드의 setter 메소드
    public void setName(String name) {
    	this.name = name;
    	
    	public void printInfo() {
    		System.out.println(name= ","+ age + ","+ score);
    		
    	
    	Student s1 = new Student();
    	
    }
    
    }
