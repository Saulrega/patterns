package patterns.architectural.microkernel.core;

import java.util.*;

public class Kernel {
    private final Map<String, Plugin> plugins = new HashMap<>();

    public void registrarPlugin(Plugin plugin) {
        plugins.put(plugin.getNombre(), plugin);
        System.out.println("🔌 Plugin registrado: " + plugin.getNombre());
    }

    public void ejecutar(String nombrePlugin) {
        Plugin plugin = plugins.get(nombrePlugin);
        if (plugin != null) {
            plugin.ejecutar();
        } else {
            System.out.println("❌ Plugin no encontrado: " + nombrePlugin);
        }
    }
}
