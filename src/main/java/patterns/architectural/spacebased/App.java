package patterns.architectural.spacebased;

import patterns.architectural.spacebased.core.*;

public class App {
    public static void main(String[] args) {
        EspacioCompartido espacio = new EspacioCompartido();

        for (int i = 1; i <= 10; i++) {
            espacio.agregarTarea("Tarea-" + i);
        }

        Thread nodo1 = new Thread(new UnidadDeProcesamiento("Nodo-1", espacio));
        Thread nodo2 = new Thread(new UnidadDeProcesamiento("Nodo-2", espacio));

        nodo1.start();
        nodo2.start();
    }
}
