package patterns.structural.bridge;

public class Radio implements Device {
    private boolean on = false;
    private int volume = 30;

    public boolean isEnabled() {
        return on;
    }

    public void enable() {
        on = true;
        System.out.println("Radio encendida");
    }

    public void disable() {
        on = false;
        System.out.println("Radio apagada");
    }

    public void setVolume(int percent) {
        volume = percent;
    }

    public int getVolume() {
        return volume;
    }
}
