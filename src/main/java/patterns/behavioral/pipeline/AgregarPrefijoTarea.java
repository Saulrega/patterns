package patterns.behavioral.pipeline;

public class AgregarPrefijoTarea implements Tarea {
    @Override
    public String ejecutar(String entrada) {
        return "Procesado: " + entrada;
    }
}

