package com.kh.model.set;

import java.util.Objects;

public class Student{
  
  public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getScore() {
		return score;
	}
	public void setScore(double score) {
		this.score = score;
	}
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
  @Override
  public String toString() {
	return "Student [name=" + name + ", age=" + age + ", score=" + score + "]";
  }
  @Override
  public int hashCode() {
	return Objects.hash(Integer.valueOf(age), name);
  }
  @Override
  public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Student other = (Student) obj;
	return age == other.age && Objects.equals(name, other.name);
  }
  
}
  