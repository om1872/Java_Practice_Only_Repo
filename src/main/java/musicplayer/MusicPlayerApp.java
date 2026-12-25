package musicplayer;

import musicplayer.interfaces.IPlayer;
import musicplayer.interfaces.IPlayingStrategy;
import musicplayer.managers.DeviceManager;
import musicplayer.managers.PlaylistManager;
import musicplayer.managers.SongManager;
import musicplayer.model.DeviceType;
import musicplayer.model.Playlist;
import musicplayer.model.Song;
import musicplayer.player.SimplePlayer;
import musicplayer.playingstrategies.Sequential;

public class MusicPlayerApp {
    public static void main(String[] args) {
        SongManager songManager = SongManager.getInstance();
        PlaylistManager playlistManager = PlaylistManager.getInstance();
        DeviceManager deviceManager = DeviceManager.getInstance();

        Song s1 = songManager.createSong("master", "/songs/master.mp3");
        Song s2 = songManager.createSong("devil", "/songs/devil.mp3");
        Song s3 = songManager.createSong("game", "/songs/game.mp3");

        // Headphones connect
        deviceManager.connect(DeviceType.HEADPHONES);

        // Play, pause, and resume the same song
        IPlayer player = new SimplePlayer();
        player.play(s1);
        player.pause();
        player.play(s1);

        Playlist p1 = playlistManager.createPlaylist("fav");
        p1.addSong(s1);
        p1.addSong(s2);

        // Set Playing Strategy
        IPlayingStrategy sequential = new Sequential();

        player.playPlaylist(p1.getName(), sequential);
    }
}
