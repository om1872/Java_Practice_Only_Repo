package musicplayer.model;

public class Song {
    private final String name;
    private final String path;

    public Song(String name, String path) {
        this.name = name;
        this.path = path;
    }

    public String getSong() {
        return this.path;
    }

    public String getName() {
        return this.name;
    }
}
