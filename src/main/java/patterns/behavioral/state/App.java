package patterns.behavioral.state;

public class App {
    public static void main(String[] args) {
        SalaReunion sala = new SalaReunion();

        sala.reservar(); // Pasa a reservado
        sala.usar();     // Pasa a en uso
        sala.reservar(); // No se puede
        sala.liberar();  // Vuelve a disponible
    }
}

