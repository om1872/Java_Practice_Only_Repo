package musicplayer.managers;

import musicplayer.adapters.BluetoothSpeakerAdapter;
import musicplayer.adapters.HeadphonesAdapter;
import musicplayer.adapters.WiredSpeakerAdapter;
import musicplayer.interfaces.IOutputAdapter;
import musicplayer.model.DeviceType;

public class DeviceManager {
    private IOutputAdapter currentConnectedAdapter;
    private static DeviceManager instance;

    private DeviceManager() {}

    public static DeviceManager getInstance() {
        if (instance == null) {
            instance = new DeviceManager();
        }
        return instance;
    }

    public IOutputAdapter connect(DeviceType deviceType) {
        IOutputAdapter adapter = switch (deviceType) {
            case WIRED_SPEAKER -> new WiredSpeakerAdapter();
            case HEADPHONES -> new HeadphonesAdapter();
            case BLUETOOTH_SPEAKER -> new BluetoothSpeakerAdapter();
        };
        adapter.connect();
        return currentConnectedAdapter = adapter;
    }

    public IOutputAdapter getCurrentConnectedAdapter() {
        return currentConnectedAdapter;
    }
}
