package patterns.behavioral.state;

public class EstadoDisponible implements Estado {
    @Override
    public void reservar(SalaReunion sala) {
        System.out.println("📌 Reservando sala...");
        sala.setEstado(new EstadoReservado());
    }

    @Override
    public void liberar(SalaReunion sala) {
        System.out.println("⚠️ La sala ya está disponible.");
    }

    @Override
    public void usar(SalaReunion sala) {
        System.out.println("🏢 Sala ahora está en uso.");
        sala.setEstado(new EstadoEnUso());
    }
}

