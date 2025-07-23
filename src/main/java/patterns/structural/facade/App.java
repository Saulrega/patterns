package patterns.structural.facade;

public class App {
    public static void main(String[] args) {
        AudioSystem audio = new AudioSystem();
        VideoSystem video = new VideoSystem();
        LightingSystem lights = new LightingSystem();

        HomeTheaterFacade facade = new HomeTheaterFacade(audio, video, lights);
        facade.watchMovie("Matrix");
        facade.endMovie();
    }
}
