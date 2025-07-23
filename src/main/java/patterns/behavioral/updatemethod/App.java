package patterns.behavioral.updatemethod;

public class App {
    public static void main(String[] args) {
        Juego juego = new Juego();

        juego.agregarEntidad(new Jugador());
        juego.agregarEntidad(new Enemigo());

        for (int i = 0; i < 3; i++) {
            juego.ejecutarCiclo();
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}

