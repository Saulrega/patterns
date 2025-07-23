package patterns.behavioral.gameloop;

public class GameLoop {

    private final Juego juego;
    private final int retrasoMs = 1000; // 1 segundo por frame

    public GameLoop(Juego juego) {
        this.juego = juego;
    }

    public void iniciar() {
        while (!juego.estaTerminado()) {
            juego.actualizar();
            juego.renderizar();
            esperar();
        }
        System.out.println("✅ Juego terminado.");
    }

    private void esperar() {
        try {
            Thread.sleep(retrasoMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
