package patterns.behavioral.state;

public class SalaReunion {
    private Estado estado;

    public SalaReunion() {
        this.estado = new EstadoDisponible(); // Estado inicial
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void reservar() {
        estado.reservar(this);
    }

    public void liberar() {
        estado.liberar(this);
    }

    public void usar() {
        estado.usar(this);
    }
}

