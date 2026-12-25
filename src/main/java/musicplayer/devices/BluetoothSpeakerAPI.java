package musicplayer.devices;

public class BluetoothSpeakerAPI {
    private static BluetoothSpeakerAPI instance;

    private BluetoothSpeakerAPI() {}

    public static BluetoothSpeakerAPI getInstance() {
        if(instance == null) {
            instance = new BluetoothSpeakerAPI();
        }
        return instance;
    }

    public void connectBluetoothSpeaker() {
        System.out.println("BluetoothSpeaker connected");
    }

    public void playOnBluetoothSpeaker(String data) {
        System.out.println("BluetoothSpeaker playing on " + data);
    }
}
