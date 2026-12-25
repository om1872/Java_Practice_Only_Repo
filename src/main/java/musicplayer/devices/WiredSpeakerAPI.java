package musicplayer.devices;

public class WiredSpeakerAPI {
    private static WiredSpeakerAPI instance;

    private WiredSpeakerAPI() {}

    public static WiredSpeakerAPI getInstance() {
        if(instance == null) {
            instance = new WiredSpeakerAPI();
        }
        return instance;
    }

    public void connectWiredSpeaker() {
        System.out.println("WiredSpeaker connected");
    }

    public void playOnWiredSpeaker(String data) {
        System.out.println("WiredSpeaker playing on " + data);
    }

    public void resumeOnWiredSpeaker() {
        System.out.println("WiredSpeaker resuming playback");
    }
}
