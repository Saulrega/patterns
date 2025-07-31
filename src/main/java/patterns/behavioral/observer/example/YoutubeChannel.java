package patterns.behavioral.observer.example;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel {

    private List<Observer> subscribers = new ArrayList<>();
    private String name;

    public YoutubeChannel(String name) {
        this.name = name;
    }

    public void subscribe(Observer observer){
        this.subscribers.add(observer);
        System.out.println("Nuevo suscriptor al canal: " + this.name);
    }

    public void unsubscribe(Observer observer){
        this.subscribers = this.subscribers
                .stream()
                .filter(subscriber -> subscriber != observer)
                .toList();
        System.out.println("Un suscriptor se ha dado de baja: ");
    }

    public void uploadVideo(String videoTitle){
        System.out.println("El canal " + this.name + " ha subido un nuevo video: " + videoTitle);

        this.subscribers.forEach(sub -> sub.notificar(videoTitle));
    }
}
