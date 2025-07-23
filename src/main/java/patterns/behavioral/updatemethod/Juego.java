package patterns.behavioral.updatemethod;

import java.util.ArrayList;
import java.util.List;

public class Juego {
    private final List<Entidad> entidades = new ArrayList<>();

    public void agregarEntidad(Entidad entidad) {
        entidades.add(entidad);
    }

    public void ejecutarCiclo() {
        System.out.println("🌀 Ciclo de actualización:");
        for (Entidad e : entidades) {
            e.update();
        }
        System.out.println();
    }
}

