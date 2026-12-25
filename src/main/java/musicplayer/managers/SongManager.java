package musicplayer.managers;

import musicplayer.model.Song;

public class SongManager {
    private static SongManager instance;
    private SongManager() {}

    public static SongManager getInstance() {
        if (instance == null) {
            instance = new SongManager();
        }
        return instance;
    }

    public Song createSong(String songName, String path) {
        return new Song(songName, path);
    }
}
