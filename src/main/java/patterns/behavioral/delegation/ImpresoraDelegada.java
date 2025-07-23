package patterns.behavioral.delegation;

public class ImpresoraDelegada implements Impresora {
    private final Impresora impresora;

    public ImpresoraDelegada(Impresora impresora) {
        this.impresora = impresora;
    }

    @Override
    public void imprimir(String mensaje) {
        // delega la tarea
        impresora.imprimir(mensaje);
    }
}

