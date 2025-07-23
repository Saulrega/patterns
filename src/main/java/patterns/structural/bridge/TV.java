package patterns.structural.bridge;

public class TV implements Device {
    private boolean on = false;
    private int volume = 50;

    public boolean isEnabled() {
        return on;
    }

    public void enable() {
        on = true;
        System.out.println("TV encendida");
    }

    public void disable() {
        on = false;
        System.out.println("TV apagada");
    }

    public void setVolume(int percent) {
        volume = percent;
    }

    public int getVolume() {
        return volume;
    }
}
