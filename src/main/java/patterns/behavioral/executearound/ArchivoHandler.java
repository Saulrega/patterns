package patterns.behavioral.executearound;

public class ArchivoHandler {

    public void manejarArchivo(String ruta, ArchivoOperacion operacion) {
        System.out.println("📂 Abriendo archivo: " + ruta);
        String contenido = "Línea 1\nLínea 2\nLínea 3"; // Simula lectura

        try {
            operacion.ejecutar(contenido);
        } finally {
            System.out.println("📁 Cerrando archivo: " + ruta);
        }
    }
}

