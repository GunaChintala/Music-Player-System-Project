package com.pojo;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
	String name;
	List<Song> ListOfSongs;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Song> getListOfSongs() {
		return ListOfSongs;
	}
	public void setListOfSongs(List<Song> listOfSongs) {
		ListOfSongs = listOfSongs;
	}
	
	@Override
	public String toString() {
		return "Playlist [name=" + name + ", ListOfSongs=" + ListOfSongs + "]";
	}
	public Playlist(String name, List<Song> listOfSongs) {
		super();
		this.name = name;
		ListOfSongs = listOfSongs;
	}
	public Playlist(String playListName) {
		super();
		this.name=playListName;
		this.ListOfSongs=new ArrayList<>();
		
	}
	
}
