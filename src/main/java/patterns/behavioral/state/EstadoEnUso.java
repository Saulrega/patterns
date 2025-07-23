package patterns.behavioral.state;

public class EstadoEnUso implements Estado {
    @Override
    public void reservar(SalaReunion sala) {
        System.out.println("⚠️ No se puede reservar, la sala está en uso.");
    }

    @Override
    public void liberar(SalaReunion sala) {
        System.out.println("🔚 Uso finalizado, sala disponible.");
        sala.setEstado(new EstadoDisponible());
    }

    @Override
    public void usar(SalaReunion sala) {
        System.out.println("⚠️ La sala ya está en uso.");
    }
}

