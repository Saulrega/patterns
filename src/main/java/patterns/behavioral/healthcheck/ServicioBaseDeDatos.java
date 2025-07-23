package patterns.behavioral.healthcheck;

public class ServicioBaseDeDatos implements HealthIndicator {

    @Override
    public boolean estaSaludable() {
        // Simulación de chequeo (ej. ping a la DB)
        return true; // Cambiar a false para simular fallo
    }

    @Override
    public String nombre() {
        return "Base de Datos";
    }
}

