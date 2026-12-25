package musicplayer.playingstrategies;

import java.util.List;
import musicplayer.interfaces.IPlayingStrategy;
import musicplayer.model.Song;

public class Custom implements IPlayingStrategy {
    private List<Song> songs = List.of();

    public Custom() {}

    public Custom(List<Song> songs) {
        setSongs(songs);
    }

    @Override
    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

    @Override
    public Song next() {
        return null;
    }

    @Override
    public Song previous() {
        return null;
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public boolean hasPrevious() {
        return false;
    }
}
