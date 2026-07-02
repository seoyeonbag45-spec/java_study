package com.kh.music.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.kh.music.model.compare.AscTitle;
import com.kh.music.model.vo.Music;

public class MusicController {
	private List<Music> list = new ArrayList<>();
	private Music m; 
	
	private final String FILE_NAME = "musiclist.txt";
	
	public MusicController() {
		//프로그램이 처음 실행되었을 때 (현재객체 생성)
		//파일에 저장된 내용 읽어와서 리스트에 추가
		fileLoad();
	}
	
	private void fileLoad() {
		// 입력용 스트림
		try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
			String content;
			while ((content = br.readLine())!= null) {
				if( content.contains("/")) {
					//"/' 를 기준으로 문자열 쪼개기 = 문자열.split(구분자) : String[]
					String[]datas = content.split("/"); //["가수명","곡명"]
					
					addList( new Music(datas[0],datas[1]));
				}
			}
			
		}catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	public int addList(Music music) {
		list.add(music);
		return 1;
	}
	public int addAtZerot(Music music) {
		list.add(0, music);
		return 1;
	}
	public List<Music> printAll(){
		return list;
		
	}
	public Music searchMusic(String title) {
		for(Music m : list) {
			if(m.getTitle().equals(title)) {
				return m;
			}
		}
		return null;
	}
	public Music removeMusic(String title) {
		for(int i=0; i<list.size(); i++) {
			if(m.getTitle().equals(title)) {
				return list.remove(i);
			}
		}
		return null;
		
	}
	public Music setMusic(String title, Music music) {
		for(int i=0; i<list.size(); i++) {
			//Music m =list.get(i);
			if(list.get(i).getTitle().equals(title)) {
				/*
				Music m = list.remove(i);
				list.add(i, music);
				return m;*/
				return list.set(i, music);
			}
		}
		return null;
	}
	public int ascTitle() {
		Collections.sort(list,new AscTitle());
		return 1;
		
	}
		
	public int descStinger() {
		Collections.sort(list);
		return 1;
		
	}
	/*
	 * 현재까지 등록된 전체 곡 목록 파일에 저장
	 */
	
	public int fileSave() {
		//출력용 스트림
		try(BufferedWriter bw = new BufferedWriter(new FileWriter("musiclist.txt"))){
			
			for(Music m : list) {
				String data = m.getSinger()+ "/"+ m.getTitle()+ "\n";
				
				bw.write(data);
				bw.flush();
			}
			
		}catch(IOException e) {
			e.printStackTrace();
			return 0;
		}
		return 1;
	}

}
