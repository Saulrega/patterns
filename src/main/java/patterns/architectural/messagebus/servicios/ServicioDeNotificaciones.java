package patterns.architectural.messagebus.servicios;

import patterns.architectural.messagebus.core.*;

public class ServicioDeNotificaciones implements Suscriptor {
    public void manejar(Evento evento) {
        System.out.println("📧 Notificación: " + evento.getMensaje());
    }

    public String getTipoEvento() {
        return "notificacion";
    }
}
