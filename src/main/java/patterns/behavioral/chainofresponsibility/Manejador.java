package patterns.behavioral.chainofresponsibility;

public interface Manejador {
    void manejar(String tipoMensaje, String mensaje);
    void establecerSiguiente(Manejador siguiente);
}
