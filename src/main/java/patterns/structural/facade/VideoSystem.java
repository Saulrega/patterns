package patterns.structural.facade;

public class VideoSystem {
    public void on() {
        System.out.println("Video encendido");
    }

    public void playMovie(String movie) {
        System.out.println("Reproduciendo película: " + movie);
    }

    public void off() {
        System.out.println("Video apagado");
    }
}
