package musicplayer.interfaces;

import musicplayer.model.Song;

public interface IPlayer {
    void play(Song song);
    void pause();
    void playPlaylist(String playlistName, IPlayingStrategy playingStrategy);
}
