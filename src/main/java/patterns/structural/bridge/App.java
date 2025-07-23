package patterns.structural.bridge;

public class App {
    public static void main(String[] args) {
        Device tv = new TV();
        Remote remote = new BasicRemote(tv);

        remote.togglePower();  // Enciende la TV
        remote.volumeDown();   // Baja el volumen
        ((BasicRemote) remote).mute();  // Mutea

        Device radio = new Radio();
        Remote radioRemote = new Remote(radio);

        radioRemote.togglePower(); // Enciende la radio
        radioRemote.volumeUp();    // Sube volumen
    }
}
