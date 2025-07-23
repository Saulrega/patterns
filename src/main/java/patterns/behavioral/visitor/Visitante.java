package patterns.behavioral.visitor;

public interface Visitante {
    void visitar(Producto producto);
    void visitar(Servicio servicio);
}

