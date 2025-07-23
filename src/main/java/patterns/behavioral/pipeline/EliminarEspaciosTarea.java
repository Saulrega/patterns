package patterns.behavioral.pipeline;

public class EliminarEspaciosTarea implements Tarea {
    @Override
    public String ejecutar(String entrada) {
        return entrada.replaceAll("\\s+", "");
    }
}

