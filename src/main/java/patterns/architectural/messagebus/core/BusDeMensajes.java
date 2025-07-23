package patterns.architectural.messagebus.core;

import java.util.*;

public class BusDeMensajes {
    private final List<Suscriptor> suscriptores = new ArrayList<>();

    public void registrar(Suscriptor suscriptor) {
        suscriptores.add(suscriptor);
    }

    public void publicar(Evento evento) {
        suscriptores.stream()
                .filter(s -> s.getTipoEvento().equals(evento.getTipo()))
                .forEach(s -> s.manejar(evento));
    }
}
