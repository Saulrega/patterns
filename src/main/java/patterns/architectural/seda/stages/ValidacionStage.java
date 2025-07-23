package patterns.architectural.seda.stages;

import patterns.architectural.seda.core.*;

public class ValidacionStage extends Stage {
    public ValidacionStage(Stage siguiente) {
        super("Validación", 2, evento -> {
            System.out.println("✅ Validando: " + evento.getPedido());
            siguiente.enviar(evento);
        });
    }
}
