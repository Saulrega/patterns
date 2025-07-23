package patterns.behavioral.chainofresponsibility;

public abstract class ManejadorBase implements Manejador {
    protected Manejador siguiente;

    @Override
    public void establecerSiguiente(Manejador siguiente) {
        this.siguiente = siguiente;
    }

    protected void pasarAlSiguiente(String tipo, String mensaje) {
        if (siguiente != null) {
            siguiente.manejar(tipo, mensaje);
        } else {
            System.out.println("No hay manejador para: " + tipo);
        }
    }
}

