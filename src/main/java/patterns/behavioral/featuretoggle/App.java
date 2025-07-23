package patterns.behavioral.featuretoggle;

public class App {
    public static void main(String[] args) {
        FeatureManager featureManager = new FeatureManager();
        featureManager.activar("NUEVO_MENU");
        // featureManager.activar("MODO_EXPERTO");

        Servicio servicio = new Servicio(featureManager);
        servicio.ejecutar();
    }
}

