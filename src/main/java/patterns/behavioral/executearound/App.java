package patterns.behavioral.executearound;

public class App {
    public static void main(String[] args) {
        ArchivoHandler handler = new ArchivoHandler();

        handler.manejarArchivo("notas.txt", contenido -> {
            System.out.println("📝 Procesando contenido...");
            System.out.println(contenido.toUpperCase());
        });

        handler.manejarArchivo("log.txt", contenido -> {
            System.out.println("📈 Contando líneas...");
            long lineas = contenido.lines().count();
            System.out.println("Total líneas: " + lineas);
        });
    }
}

