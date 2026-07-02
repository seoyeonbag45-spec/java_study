package com.kh.run;

import java.util.HashMap;
import java.util.Map;

import com.kh.model.Student;

public class MapRun {
	//　Map : Key-value 구조로 데이터 관리
	// - key 값은 중복 x, value 값 중복 가능
	public static void main(String[] args) {
		
		Map<String,Student>map = new HashMap<>();
		
		// 데이터 추가 : put(키값, 벨류값)
		map.put("임수진", new Student("임수진",20,88.8));
		map.put("이승우", new Student("이승우",28,88.9));
		map.put("윤정한", new Student("윤정한",28,85.9));
		
		//데이터 조회 : get(키값) : 벨류값
		Student s = map.get("이승우");
		//조회 성공 시 데이터 출력, 실패 시 "해당 데이터가 없습니다" 출력
		if (s != null) {
			System.out.println(s);
		}else {
			System.out.println("해당 데이터가 없습니다.");
		}
		// entrySset 사용하여 조회 => 전체 순회
		for(Map.Entry<String,Student> entry : map.entrySet()) {
			System.out.println("key:"+ entry.getKey()
			+ "value:" + entry.getValue());
		}
	}

}
