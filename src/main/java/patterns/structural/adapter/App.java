package patterns.structural.adapter;

public class App {
    public static void main(String[] args) {
        MediaPlayer player = new AudioPlayer();

        player.play("mp3", "rock.mp3");
        player.play("mp4", "pelicula.mp4");
        player.play("avi", "video.avi");
    }
}
