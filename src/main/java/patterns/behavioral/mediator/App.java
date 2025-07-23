package patterns.behavioral.mediator;

public class App {
    public static void main(String[] args) {
        MediadorChat chat = new MediadorChat();

        Usuario ana = new Usuario("Ana", chat);
        Usuario bruno = new Usuario("Bruno", chat);
        Usuario clara = new Usuario("Clara", chat);

        chat.registrarUsuario(ana);
        chat.registrarUsuario(bruno);
        chat.registrarUsuario(clara);

        bruno.enviar("Hola Ana!");

        clara.enviarDirecto("Ana, ¿nos vemos después de la reunión?", ana);
    }
}

