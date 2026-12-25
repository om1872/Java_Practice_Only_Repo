package musicplayer.adapters;

import musicplayer.devices.HeadphonesAPI;
import musicplayer.interfaces.IOutputAdapter;

public class HeadphonesAdapter implements IOutputAdapter {
    private final HeadphonesAPI headphonesAPI;

    public HeadphonesAdapter() {
        headphonesAPI = HeadphonesAPI.getInstance();
    }

    public HeadphonesAdapter(HeadphonesAPI headphonesAPI) {
        this.headphonesAPI = headphonesAPI;
    }

    @Override
    public void play(String data) {
        headphonesAPI.playOnHeadphone(data);
    }

    @Override
    public void resume() {
        headphonesAPI.resumeOnHeadphone();
    }

    @Override
    public void connect() {
        headphonesAPI.connectHeadphone();
    }
}
