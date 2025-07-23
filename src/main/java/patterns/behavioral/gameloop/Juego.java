package patterns.behavioral.gameloop;

public class Juego {
    private int estado = 0;

    public void actualizar() {
        estado++;
        System.out.println("🔁 Actualizando lógica del juego. Estado: " + estado);
    }

    public void renderizar() {
        System.out.println("🎨 Dibujando estado del juego en pantalla: " + estado);
    }

    public boolean estaTerminado() {
        return estado >= 5;
    }
}

