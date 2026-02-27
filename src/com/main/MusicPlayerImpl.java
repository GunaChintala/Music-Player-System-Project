package com.main;

import java.util.ArrayList;
import java.util.List;

import com.pojo.Playlist;
import com.pojo.Song;
import com.service.MusicPlayer;

public class MusicPlayerImpl implements MusicPlayer{
	Song currentSong=null;
	List<Song> songs=new ArrayList<>();
	List<Playlist> playlists=new ArrayList<>();
	
	
	public void addSongs(Song song) {
		songs.add(song);
	}
	@Override
	public String toString() {
		return "MusicPlayerImpl [currentSong=" + currentSong + ", songs=" + songs + ", playlists=" + playlists + "]";
	}
	public void updateSong(int id,String title,String artist,double duration) {
		for(Song song: songs) {
			if(song.getId()==id) {
				song.setId(id);
				song.setTitle(title);
				song.setArtist(artist);
				song.setDuration(duration);
			}
		}
	}
	@Override
	public void deleteSong(int songId) {
//		songs.removeIf(song->song.getId()==songId);
		for(int i=0;i<songs.size();i++) {
			if(songs.get(i).getId()==songId) {
				songs.remove(i);
				System.out.println("Song with id " + songId + " has been deleted successfully");
				return;
			}
		}
		System.out.println("Song Not Found");
	}
	@Override
	public void playSong(int songId) {
		for(Song song:songs) {
			if(song.getId()==songId) {
				System.out.println("Song id with " + songId +" is started playing");
				currentSong=song;
			}
		}
	}
	@Override
	public void pauseSong() {
		if(currentSong!=null) {
			System.out.println("Song Paused with name " + currentSong.getTitle());
		}else {
			System.out.println("No song is playing");
		}
	}
	@Override
	public void stop() {
		if(currentSong!=null) {
			System.out.println("Song stopped with name " + currentSong.getTitle());
			currentSong=null;
		}else {
			System.out.println("No song is playing");
		}
	}
	@Override
	public void displayAllSongs() {
		for(Song song:songs) {
			System.out.println(song);
		}
	}
	@Override
	public void createPlayList(String playListName) {
		playlists.add(new Playlist(playListName));
		System.out.println("new play list created successfully with " + playListName+ " name");
		
	}
	@Override
	public void addSongToPlaylist(String playListName, List<Song> songs) {
		
		for(int i=0;i<playlists.size();i++) {
			Playlist playlist= playlists.get(i);
			if(playlist.getName().equals(playListName)) {
				playlist.getListOfSongs().addAll(songs);
				System.out.println("Songs added to " + playListName +" successfully");
				return;
			}
		}
	}
	@Override
	public void playPlaylist(String playListName) {
		for(int i=0;i<playlists.size();i++) {
			Playlist currplaylist=playlists.get(i);
			if(currplaylist.getName().equals(playListName)) {
				System.out.println(currplaylist);
				for(Song song:songs) {
					System.out.println("Playing " + song.getTitle() + " song now");
				}
				return;
			}
		}
		System.out.println("Playlist Not Found");
	}
}
