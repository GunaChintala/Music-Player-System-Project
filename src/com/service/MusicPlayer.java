package com.service;

import java.util.List;

import com.pojo.Song;

public interface MusicPlayer {
	
	
	void addSongs(Song song); 
	void updateSong(int id,String title,String artist,double duration);
	void deleteSong(int songId);
	void playSong(int songId);
	void pauseSong();
	void stop();
	void displayAllSongs();
	void createPlayList(String playListName);
	void addSongToPlaylist(String playListName,List<Song> songs);
	void playPlaylist(String playListName);
	
}
