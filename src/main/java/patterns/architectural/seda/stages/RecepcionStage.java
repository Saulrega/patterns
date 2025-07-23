package patterns.architectural.seda.stages;

import patterns.architectural.seda.core.*;

public class RecepcionStage extends Stage {
    public RecepcionStage(Stage siguiente) {
        super("Recepcion", 2, evento -> {
            System.out.println("📥 Recepción: " + evento.getPedido());
            siguiente.enviar(evento);
        });
    }
}