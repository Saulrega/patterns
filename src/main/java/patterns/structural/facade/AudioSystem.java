package patterns.structural.facade;

public class AudioSystem {
    public void on() {
        System.out.println("Audio encendido");
    }

    public void setVolume(int level) {
        System.out.println("Volumen ajustado a " + level);
    }

    public void off() {
        System.out.println("Audio apagado");
    }
}
