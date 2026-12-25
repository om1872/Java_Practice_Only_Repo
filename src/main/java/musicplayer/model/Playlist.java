package musicplayer.model;

import java.util.*;

public class Playlist {
    private final String name;
    private List<Song> songs;

    public Playlist(String name) {
        this(name, List.of());
    }

    public Playlist(String name, List<Song> songs) {
        this.name = name;
        this.songs = new ArrayList<>(songs);
    }

    public String getName() {
        return name;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

    public void addSong(Song song) {
        this.songs.add(song);
    }

    public void removeSong(Song song) {
        this.songs.remove(song);
    }
}
