package patterns.behavioral.pipeline;

import java.util.ArrayList;
import java.util.List;

public class Pipeline {
    private final List<Tarea> tareas = new ArrayList<>();

    public Pipeline agregarTarea(Tarea tarea) {
        tareas.add(tarea);
        return this;
    }

    public String ejecutar(String entrada) {
        String resultado = entrada;
        for (Tarea tarea : tareas) {
            resultado = tarea.ejecutar(resultado);
        }
        return resultado;
    }
}

