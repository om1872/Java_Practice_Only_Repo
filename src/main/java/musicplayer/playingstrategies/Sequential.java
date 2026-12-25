package musicplayer.playingstrategies;

import java.util.List;
import musicplayer.interfaces.IPlayingStrategy;
import musicplayer.model.Song;

public class Sequential implements IPlayingStrategy {
    private List<Song> songs = List.of();
    private int currentIndex = 0;

    public Sequential() {}

    public Sequential(List<Song> songs) {
        setSongs(songs);
    }

    @Override
    public void setSongs(List<Song> songs) {
        this.songs = songs;
        this.currentIndex = 0;
    }

    @Override
    public Song next() {
        return songs.get(currentIndex++);
    }

    @Override
    public Song previous() {
        return songs.get(currentIndex--);
    }

    public boolean hasNext() {
        return currentIndex < songs.size();
    }

    public boolean hasPrevious() {
        return currentIndex >= 0;
    }
}
