package patterns.architectural.messagebus;

import patterns.architectural.messagebus.core.*;
import patterns.architectural.messagebus.servicios.*;

public class App {
    public static void main(String[] args) {
        BusDeMensajes bus = new BusDeMensajes();

        bus.registrar(new ServicioDeLogs());
        bus.registrar(new ServicioDeNotificaciones());

        bus.publicar(new Evento("log", "Usuario inició sesión"));
        bus.publicar(new Evento("notificacion", "Nuevo mensaje recibido"));
        bus.publicar(new Evento("log", "Usuario cerró sesión"));
    }
}
