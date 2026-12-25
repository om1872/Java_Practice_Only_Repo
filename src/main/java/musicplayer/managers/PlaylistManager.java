package musicplayer.managers;

import java.util.*;
import musicplayer.model.Playlist;
import musicplayer.model.Song;

public class PlaylistManager {
    private static PlaylistManager instance;
    public static PlaylistManager getInstance() {
        if (instance == null) {
            instance = new PlaylistManager();
        }
        return instance;
    }
    private PlaylistManager() {
    }

    private Map<String, Playlist> playlists = new HashMap<>();

    public Playlist createPlaylist(String playlistName) {
        return createPlaylist(playlistName, List.of());
    }

    public Playlist createPlaylist(String playlistName, List<Song> songList) {
        if(playlists.containsKey(playlistName)) {
            throw new RuntimeException("Playlist already exists!");
        }

        Playlist newPlaylist = new Playlist(playlistName, songList);
        playlists.put(playlistName, newPlaylist);
        return newPlaylist;
    }

    public void addSongToPlaylist(String playListName, Song song) {
        if(song == null) {
            System.out.println("No song provided");
            return;
        }

        if(!playlists.containsKey(playListName)) {
            System.out.println("Playlist does not exist");
            return;
        }

        playlists.get(playListName).addSong(song);
    }

    public Playlist getPlaylist(String playlistName) {
        if(playlists.containsKey(playlistName)) {
            return playlists.get(playlistName);
        }
        throw new RuntimeException("Playlist does not exist");
    }
}
