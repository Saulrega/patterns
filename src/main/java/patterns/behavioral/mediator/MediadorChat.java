package patterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

public class MediadorChat implements Mediador {
    private final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void enviarMensaje(String mensaje, Usuario emisor) {
        for (Usuario usuario : usuarios) {
            if (!usuario.equals(emisor)) {
                usuario.recibir(mensaje);
            }
        }
    }

    @Override
    public void enviarMensajeDirecto(String mensaje, Usuario emisor, Usuario receptor) {
        if (usuarios.contains(receptor)) {
            System.out.println("📬 [Mensaje privado de " + emisor.getNombre() + " a " + receptor.getNombre() + "]");
            receptor.recibir("(Privado de " + emisor.getNombre() + ") " + mensaje);
        } else {
            System.out.println("⚠️ Usuario " + receptor.getNombre() + " no registrado.");
        }
    }


    @Override
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
}

