package patterns.architectural.spacebased.core;

public class UnidadDeProcesamiento implements Runnable {
    private final String nombre;
    private final EspacioCompartido espacio;

    public UnidadDeProcesamiento(String nombre, EspacioCompartido espacio) {
        this.nombre = nombre;
        this.espacio = espacio;
    }

    public void run() {
        while (espacio.hayTareas()) {
            String tarea = espacio.tomarTarea();
            if (tarea != null) {
                System.out.println("⚙️ " + nombre + " procesando: " + tarea);
                try {
                    Thread.sleep(500); // simulamos trabajo
                } catch (InterruptedException ignored) {}
            }
        }
    }
}
