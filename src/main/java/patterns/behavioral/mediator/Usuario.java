package patterns.behavioral.mediator;

public class Usuario {
    private final String nombre;
    private final Mediador mediador;

    public Usuario(String nombre, Mediador mediador) {
        this.nombre = nombre;
        this.mediador = mediador;
    }

    public void enviar(String mensaje) {
        System.out.println("📤 [" + nombre + "] Enviando: " + mensaje);
        mediador.enviarMensaje(mensaje, this);
    }

    public void enviarDirecto(String mensaje, Usuario receptor) {
        System.out.println("📤 [" + nombre + "] Enviando mensaje privado a [" + receptor.getNombre() + "]");
        mediador.enviarMensajeDirecto(mensaje, this, receptor);
    }


    public void recibir(String mensaje) {
        System.out.println("📩 [" + nombre + "] Recibido: " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }

}

