package patterns.behavioral.observer;

public class App {
    public static void main(String[] args) {
        EstacionClima estacion = new EstacionClima();

        Observador pantalla1 = new PantallaTemperatura("Pantalla Principal");
        Observador pantalla2 = new PantallaTemperatura("Pantalla Remota");

        estacion.registrarObservador(pantalla1);
        estacion.registrarObservador(pantalla2);

        estacion.setTemperatura(25.5f);  // Notifica a ambos
        estacion.setTemperatura(27.3f);  // Notifica a ambos
    }
}

