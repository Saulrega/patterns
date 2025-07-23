package patterns.architectural.soa.core;

import java.util.*;

public class Bus {
    private final Map<String, Servicio> servicios = new HashMap<>();

    public void registrar(Servicio servicio) {
        servicios.put(servicio.getNombre(), servicio);
        System.out.println("📡 Servicio registrado: " + servicio.getNombre());
    }

    public void invocar(String nombreServicio) {
        Servicio servicio = servicios.get(nombreServicio);
        if (servicio != null) {
            servicio.ejecutar();
        } else {
            System.out.println("❌ Servicio no encontrado: " + nombreServicio);
        }
    }
}
