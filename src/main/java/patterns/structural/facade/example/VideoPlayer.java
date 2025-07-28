package patterns.structural.facade.example;

public class VideoPlayer {

    public void on(){
        System.out.println("Video player encendido");
    }

    public void play(String  movie){
        System.out.println("Reproduciendo " + movie);
    }

    public void stop(){
        System.out.println("Película detenida");
    }

    public void off(){
        System.out.println("Video player apagado");
    }


}
