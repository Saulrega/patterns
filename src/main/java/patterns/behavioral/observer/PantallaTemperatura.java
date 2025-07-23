package patterns.behavioral.observer;

public class PantallaTemperatura implements Observador {
    private final String nombre;

    public PantallaTemperatura(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(float temperatura) {
        System.out.println("📺 [" + nombre + "] Nueva temperatura: " + temperatura + "°C");
    }
}

