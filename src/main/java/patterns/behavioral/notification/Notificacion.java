package patterns.behavioral.notification;

import java.util.ArrayList;
import java.util.List;

public class Notificacion {
    private final List<String> errores = new ArrayList<>();

    public void agregarError(String mensaje) {
        errores.add(mensaje);
    }

    public boolean tieneErrores() {
        return !errores.isEmpty();
    }

    public List<String> getErrores() {
        return errores;
    }

    public void imprimirErrores() {
        errores.forEach(error -> System.out.println("❗ " + error));
    }
}

