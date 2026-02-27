package com.main;

import java.util.ArrayList;
import java.util.List;

import com.pojo.Song;

public class MusicPlayerTestingClass {
	public static void main(String[] args) {
		Song song1=new Song(1,"Chadukondi Firstuu","Meghana",5);
		Song song2=new Song(2,"Rakthapinjiri roi","Kalyan",6);
		Song song3=new Song(3,"Odiyamma bunty","Bunty",3);
		Song song4=new Song(4,"English for you","Principal",1);
		
		
		// First Task..
		System.out.println("Task 1 ");
		MusicPlayerImpl songs=new MusicPlayerImpl();
		songs.addSongs(song1);
		songs.addSongs(song2);
		songs.addSongs(song3);
		songs.addSongs(song4);
		System.out.println(songs);
		System.out.println("--------------------------------");
		// Second Task..
		System.out.println("Task 2 ");
		songs.updateSong(2, "Rakthapinjiri roi busakodthundhi roi", "Raghava", 5);
		System.out.println(songs);
		System.out.println("----------------------------------");
		
		// Third Task..
		System.out.println("Task 3 ");
		songs.deleteSong(4);
		System.out.println(songs);
		System.out.println("-------------------------------------");
		
		System.out.println("Task 4 ");
		songs.playSong(2);
		System.out.println(songs);
		System.out.println("-------------------------------------");
		
		System.out.println("Task 5");
		songs.pauseSong();
		System.out.println(songs);
		System.out.println("-------------------------------------");
		
		System.out.println("Task 6 ");
		songs.displayAllSongs();
		System.out.println("Displayed all songs successfully");
		System.out.println("--------------------------------------");
		
		System.out.println("Task 7 ");
		songs.createPlayList("E nagaraniki em ayyindhi");
		System.out.println("Playlist created successfully");
		System.out.println(songs);
		System.out.println("---------------------------------------");
		
		System.out.println("Taks 8 ");
		List<Song> songsToAdd=new ArrayList<>();
		Song song5=new Song(5,"Aagi Aagi" ,"Anurag" ,6.48);
		Song song6=new Song(6,"Collegee Agelone" ,"Wilson" ,2.38);
		Song song7=new Song(7,"Swagatham Suswagatham" ,"Cisco" ,2.02);
		songsToAdd.add(song5);
		songsToAdd.add(song6);
		songsToAdd.add(song7);
		songs.addSongToPlaylist("E nagaraniki em ayyindhi",songsToAdd);
		System.out.println(songsToAdd);
		System.out.println("---------------------------------------");
		
		System.out.println("Task 9 ");
		songs.playPlaylist("E nagaraniki em ayyindhi");
		
	}
}
