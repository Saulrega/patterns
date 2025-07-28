package patterns.structural.facade.example;

public class HomeTheaterFacade {

    private Projector projector;
    private SoundSystem soundSystem;
    private VideoPlayer videoPlayer;
    private PopCornMaker popCornMaker;

    public HomeTheaterFacade(Projector projector,
                             SoundSystem soundSystem,
                             VideoPlayer videoPlayer,
                             PopCornMaker popCornMaker) {
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.videoPlayer = videoPlayer;
        this.popCornMaker = popCornMaker;
    }


    public void watchMovie(String movie){
        System.out.println("\n\nPreparanado para ver " + movie);
        this.projector.turnOn();
        this.soundSystem.on();
        this.popCornMaker.poppingPopCorn();
        this.videoPlayer.on();
        this.videoPlayer.play(movie);

        System.out.println("Disfruta la película");
    }

    public void endWatchingMovie(){
        System.out.println("\n\nPreparanado para ver detener la película");
        this.projector.turnOff();
        this.popCornMaker.turnOffPoppingPopCorn();
        this.videoPlayer.stop();
        this.videoPlayer.off();
        this.soundSystem.off();

        System.out.println("Sistema apagado");
    }
}
