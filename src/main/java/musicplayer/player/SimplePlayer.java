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
    private IOutputAdapter playbackAdapter;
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

        if (isPaused && currentSong == song && playbackAdapter == outputAdapter) {
            outputAdapter.resume();
            isPaused = false;
            return;
        }

        outputAdapter.play(song.getSong());
        currentSong = song;
        playbackAdapter = outputAdapter;
        isPaused = false;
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
        playbackAdapter = null;
        isPaused = false;
    }
}
