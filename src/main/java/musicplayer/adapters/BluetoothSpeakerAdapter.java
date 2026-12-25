package musicplayer.adapters;

import musicplayer.devices.BluetoothSpeakerAPI;
import musicplayer.interfaces.IOutputAdapter;

public class BluetoothSpeakerAdapter implements IOutputAdapter {
    private final BluetoothSpeakerAPI bluetoothSpeakerAPI;

    public BluetoothSpeakerAdapter() {
        bluetoothSpeakerAPI = BluetoothSpeakerAPI.getInstance();
    }

    public BluetoothSpeakerAdapter(BluetoothSpeakerAPI bluetoothSpeakerAPI) {
        this.bluetoothSpeakerAPI = bluetoothSpeakerAPI;
    }
    @Override
    public void play(String data) {
        bluetoothSpeakerAPI.playOnBluetoothSpeaker(data);
    }

    @Override
    public void resume() {
        bluetoothSpeakerAPI.resumeOnBluetoothSpeaker();
    }

    @Override
    public void connect() {
        bluetoothSpeakerAPI.connectBluetoothSpeaker();
    }
}
