package patterns.architectural.messagebus.servicios;

import patterns.architectural.messagebus.core.*;

public class ServicioDeLogs implements Suscriptor {
    public void manejar(Evento evento) {
        System.out.println("📓 LOG: " + evento.getMensaje());
    }

    public String getTipoEvento() {
        return "log";
    }
}
