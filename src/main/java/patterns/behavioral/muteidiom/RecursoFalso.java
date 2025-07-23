package patterns.behavioral.muteidiom;

public class RecursoFalso implements AutoCloseable {
    private final String nombre;

    public RecursoFalso(String nombre) {
        this.nombre = nombre;
        System.out.println("🟢 Abierto recurso: " + nombre);
    }

    public void hacerAlgo() {
        System.out.println("🔧 Ejecutando operación con: " + nombre);
        if ("fallido".equals(nombre)) {
            throw new RuntimeException("❌ Error durante operación.");
        }
    }

    @Override
    public void close() throws Exception {
        System.out.println("🟡 Cerrando recurso: " + nombre);
        if ("fallido".equals(nombre)) {
            throw new Exception("⚠️ Error al cerrar recurso: " + nombre);
        }
    }
}

