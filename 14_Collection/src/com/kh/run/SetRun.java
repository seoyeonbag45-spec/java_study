package com.kh.run;

import java.util.HashSet;
import java.util.Set;

import com.kh.model.set.Student;

public class SetRun {
	//Set : 순서가 없고, 중복이 허용되지 않음

	public static void main(String[] args) {
	  // 선언 및 생성
		Set<Student> set = new HashSet<>(); 
		
		//데이터 추가
		set.add(new Student("임수진",20,80.8));
		set.add(new Student("장재영",20,89.9));
		set.add(new Student("김동주",20,99.8));
		
		set.add( new Student("임수진",20, 80));
		
		System.out.println("저장된 학생 수 :"+ set.size());
		for(Student s : set) {
			System.out.println(s);
		}
	}

}
