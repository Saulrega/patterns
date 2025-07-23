package patterns.architectural.spacebased.core;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class EspacioCompartido {
    private final Queue<String> tareas = new ConcurrentLinkedQueue<>();

    public void agregarTarea(String tarea) {
        tareas.add(tarea);
    }

    public String tomarTarea() {
        return tareas.poll();
    }

    public boolean hayTareas() {
        return !tareas.isEmpty();
    }
}
