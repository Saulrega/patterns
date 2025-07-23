package patterns.structural.bridge;

public class BasicRemote extends Remote {
    public BasicRemote(Device device) {
        super(device);
    }

    public void mute() {
        System.out.println("Mute activado");
        device.setVolume(0);
    }
}
