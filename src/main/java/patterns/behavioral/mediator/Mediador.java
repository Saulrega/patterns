package patterns.behavioral.mediator;

public interface Mediador {
    void enviarMensaje(String mensaje, Usuario emisor);
    void enviarMensajeDirecto(String mensaje, Usuario emisor, Usuario receptor);
    void registrarUsuario(Usuario usuario);
}

