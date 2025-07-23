package patterns.behavioral.gameloop;

public class App {
    public static void main(String[] args) {
        Juego juego = new Juego();
        GameLoop bucle = new GameLoop(juego);
        bucle.iniciar();
    }
}

