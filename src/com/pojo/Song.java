package com.pojo;

public class Song {
	int id;
	String title;
	String artist;
	double duration;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getArtist() {
		return artist;
	}
	public void setArtist(String artist) {
		this.artist = artist;
	}
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	@Override
	public String toString() {
		return "Song [id=" + id + ", title=" + title + ", artist=" + artist + ", duration=" + duration + "]";
	}
	public Song(int id, String title, String artist, double duration) {
		super();
		this.id = id;
		this.title = title;
		this.artist = artist;
		this.duration = duration;
	}
}
