package patterns.behavioral.featuretoggle;

public class Servicio {
    private final FeatureManager manager;

    public Servicio(FeatureManager manager) {
        this.manager = manager;
    }

    public void ejecutar() {
        if (manager.estaActivo("NUEVO_MENU")) {
            System.out.println("🆕 Mostrando el nuevo menú con UI modernizada.");
        } else {
            System.out.println("📜 Mostrando el menú clásico.");
        }

        if (manager.estaActivo("MODO_EXPERTO")) {
            System.out.println("🔧 Modo experto activado con más configuraciones.");
        } else {
            System.out.println("🔒 Modo básico activado.");
        }
    }
}

