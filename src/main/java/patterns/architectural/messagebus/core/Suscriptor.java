package patterns.architectural.messagebus.core;

public interface Suscriptor {
    void manejar(Evento evento);
    String getTipoEvento();
}
