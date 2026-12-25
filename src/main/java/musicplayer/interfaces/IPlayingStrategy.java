package musicplayer.interfaces;

import java.util.List;
import musicplayer.model.Song;

public interface IPlayingStrategy {
    /** Loads the selected playlist's songs and resets playback order. */
    void setSongs(List<Song> songs);

    Song next();

    Song previous();

    boolean hasNext();

    boolean hasPrevious();
}
