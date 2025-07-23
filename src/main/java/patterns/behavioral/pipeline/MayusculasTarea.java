package patterns.behavioral.pipeline;

public class MayusculasTarea implements Tarea {
    @Override
    public String ejecutar(String entrada) {
        return entrada.toUpperCase();
    }
}

