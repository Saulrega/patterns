package patterns.architectural.seda;

import patterns.architectural.seda.core.*;
import patterns.architectural.seda.stages.*;

public class App {
    public static void main(String[] args) throws InterruptedException {
        AlmacenamientoStage almacenamiento = new AlmacenamientoStage();
        ValidacionStage validacion = new ValidacionStage(almacenamiento);
        RecepcionStage recepcion = new RecepcionStage(validacion);

        for (int i = 1; i <= 5; i++) {
            Pedido pedido = new Pedido("P" + i, "Producto-" + i);
            recepcion.enviar(new Evento(pedido));
        }

        Thread.sleep(3000); // Esperamos que termine el procesamiento
    }
}
