package patterns.behavioral.state;

public class EstadoReservado implements Estado {
    @Override
    public void reservar(SalaReunion sala) {
        System.out.println("⚠️ La sala ya está reservada.");
    }

    @Override
    public void liberar(SalaReunion sala) {
        System.out.println("🔓 Liberando sala...");
        sala.setEstado(new EstadoDisponible());
    }

    @Override
    public void usar(SalaReunion sala) {
        System.out.println("🏢 Usando sala reservada.");
        sala.setEstado(new EstadoEnUso());
    }
}

