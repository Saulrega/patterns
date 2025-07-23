package patterns.behavioral.healthcheck;

public class ServicioAPI implements HealthIndicator {

    @Override
    public boolean estaSaludable() {
        // Simula un chequeo HTTP
        return Math.random() > 0.3; // A veces falla
    }

    @Override
    public String nombre() {
        return "Servicio API Externa";
    }
}

