package patterns.behavioral.state;

public interface Estado {
    void reservar(SalaReunion sala);
    void liberar(SalaReunion sala);
    void usar(SalaReunion sala);
}

