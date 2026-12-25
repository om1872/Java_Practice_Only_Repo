package musicplayer.player;

import java.util.List;
import musicplayer.interfaces.IOutputAdapter;
import musicplayer.interfaces.IPlayer;
import musicplayer.interfaces.IPlayingStrategy;
import musicplayer.managers.DeviceManager;
import musicplayer.managers.PlaylistManager;
import musicplayer.model.Playlist;
import musicplayer.model.Song;

public class SimplePlayer implements IPlayer {
    private Song currentSong;
    private boolean isPaused;
    private final DeviceManager deviceManager;
    private final PlaylistManager playlistManager;

    public SimplePlayer() {
        deviceManager = DeviceManager.getInstance();
        playlistManager = PlaylistManager.getInstance();
    }

    @Override
    public void play(Song song) {
        IOutputAdapter outputAdapter = deviceManager.getCurrentConnectedAdapter();

        if(outputAdapter == null) {
            throw new IllegalStateException("No device connected");
        }

        if(currentSong == song) {
            if(isPaused) {
                System.out.println("Resuming");
                deviceManager.getCurrentConnectedAdapter().play(song.getSong());
                isPaused = false;
            } else {
                System.out.println("Replaying");
                deviceManager.getCurrentConnectedAdapter().play(song.getSong());
            }
        }

        currentSong = song;
        isPaused = false;

        deviceManager.getCurrentConnectedAdapter().play(song.getSong());
    }

    @Override
    public void pause() {
        if(currentSong == null) {
            throw new IllegalStateException("No Song is playing");
        }
        isPaused = true;
        System.out.println("Song :" + currentSong.getSong() + " is paused");
    }

    @Override
    public void playPlaylist(String playlistName, IPlayingStrategy playingStrategy) {
        Playlist playlist = playlistManager.getPlaylist(playlistName);

        if(playingStrategy == null) {
            throw new IllegalStateException("Playing strategy not set");
        }

        playingStrategy.setSongs(List.copyOf(playlist.getSongs()));

        if(currentSong != null) {
            stop();
        }

        while(playingStrategy.hasNext()) {
            Song nextSong = playingStrategy.next();
            play(nextSong);
        }
    }

    private void stop() {
        currentSong = null;
        isPaused = false;
    }
}
