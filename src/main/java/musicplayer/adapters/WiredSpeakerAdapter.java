package musicplayer.adapters;

import musicplayer.devices.WiredSpeakerAPI;
import musicplayer.interfaces.IOutputAdapter;

public class WiredSpeakerAdapter implements IOutputAdapter {
    private final WiredSpeakerAPI wiredSpeakerAPI;

    public WiredSpeakerAdapter() {
        wiredSpeakerAPI = WiredSpeakerAPI.getInstance();
    }

    public WiredSpeakerAdapter(WiredSpeakerAPI wiredSpeakerAPI) {
        this.wiredSpeakerAPI = wiredSpeakerAPI;
    }
    @Override
    public void play(String data) {
        wiredSpeakerAPI.playOnWiredSpeaker(data);
    }

    @Override
    public void resume() {
        wiredSpeakerAPI.resumeOnWiredSpeaker();
    }

    @Override
    public void connect() {
        wiredSpeakerAPI.connectWiredSpeaker();
    }
}
