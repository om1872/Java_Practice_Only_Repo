package musicplayer.devices;

public class HeadphonesAPI {
    private static HeadphonesAPI instance;

    private HeadphonesAPI() {}

    public static HeadphonesAPI getInstance() {
        if(instance == null) {
            instance = new HeadphonesAPI();
        }
        return instance;
    }

    public void connectHeadphone() {
        System.out.println("Headphone connected");
    }

    public void playOnHeadphone(String data) {
        System.out.println("Headphone playing on " + data);
    }

    public void resumeOnHeadphone() {
        System.out.println("Headphone resuming playback");
    }
}
