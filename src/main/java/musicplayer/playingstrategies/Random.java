package musicplayer.playingstrategies;

import java.util.List;
import musicplayer.interfaces.IPlayingStrategy;
import musicplayer.model.Song;

public class Random implements IPlayingStrategy {
    private List<Song> songs = List.of();
    int currentIndex;
    int lastIndex = -1;

    public Random() {}

    public Random(List<Song> songs) {
        setSongs(songs);
    }

    @Override
    public void setSongs(List<Song> songs) {
        this.songs = songs;
        this.currentIndex = 0;
        this.lastIndex = songs.size() - 1;
    }

    @Override
    public Song next() {
        currentIndex = getRandomIndex();
        return songs.get(currentIndex);
    }

    @Override
    public Song previous() {
        currentIndex = getRandomIndex();
        return songs.get(currentIndex);
    }

    @Override
    public boolean hasNext() {
        return true;
    }

    @Override
    public boolean hasPrevious() {
        return true;
    }

    public int getRandomIndex() {
        java.util.Random random = new java.util.Random();
        int idx = random.nextInt(lastIndex+1);
        int c = 0;
        while (c<10 && idx == currentIndex) {
            idx = random.nextInt(lastIndex+1);
            c++;
        }

        if(idx == currentIndex) {
            idx = Math.max(0, currentIndex-1);
        }

        return idx;
    }
}
