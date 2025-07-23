package patterns.architectural.seda.stages;

import patterns.architectural.seda.core.*;

public class AlmacenamientoStage extends Stage {
    public AlmacenamientoStage() {
        super("Almacenamiento", 1, evento -> {
            System.out.println("💾 Guardando: " + evento.getPedido());
        });
    }
}