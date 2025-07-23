package patterns.structural.facade;

public class HomeTheaterFacade {
    private final AudioSystem audio;
    private final VideoSystem video;
    private final LightingSystem lights;

    public HomeTheaterFacade(AudioSystem audio, VideoSystem video, LightingSystem lights) {
        this.audio = audio;
        this.video = video;
        this.lights = lights;
    }

    public void watchMovie(String movie) {
        System.out.println("Preparando el sistema para ver película...");
        lights.dim();
        audio.on();
        audio.setVolume(5);
        video.on();
        video.playMovie(movie);
    }

    public void endMovie() {
        System.out.println("Apagando sistema de cine en casa...");
        audio.off();
        video.off();
        lights.on();
    }
}
