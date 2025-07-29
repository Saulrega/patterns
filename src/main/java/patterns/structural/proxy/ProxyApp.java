package patterns.structural.proxy;

import patterns.structural.proxy.documents.ConfidentialDocument;
import patterns.structural.proxy.documents.DocumentProxy;
import patterns.structural.proxy.documents.Role;
import patterns.structural.proxy.documents.User;
import patterns.structural.proxy.example.MagicPortal;
import patterns.structural.proxy.example.Player;
import patterns.structural.proxy.example.SecretRoom;

/**
 * ! Patrón Proxy
 * Este patrón se utiliza para controlar el acceso a un objeto, es decir,
 * se crea un objeto que actúa como intermediario entre el cliente y el objeto real.
 *
 * * Es útil cuando necesitamos controlar el acceso a un objeto,
 * * por ejemplo, para verificar si el cliente tiene permiso
 * * para acceder a ciertos métodos o propiedades.
 *
 * https://refactoring.guru/es/design-patterns/proxy
 *
 */
public class ProxyApp {

    public static void main(String[] args) {
        MagicPortal portal = new MagicPortal(new SecretRoom());

        Player player1 = new Player("Aventurero A", 5);
        Player player2 = new Player("Aventurero B", 15);

        System.out.println("\nAventurero A intenta entrar al portal");
        portal.enter(player1);

        System.out.println("\nAventurero B intenta entrar al portal");
        portal.enter(player2);


        ConfidentialDocument confidentialDoc = new ConfidentialDocument("Este es el contenido confidencial del documento.");
        DocumentProxy proxy = new DocumentProxy(confidentialDoc);

        User user1 = new User("Juan", Role.USER);
        User user2 = new User("Ana", Role.ADMIN);

        System.out.println("\nIntento de acceso del usuario 1:");
        proxy.displayContent(user1); // Debería denegar el acceso

        System.out.println("\nPrimer intento de acceso del usuario 2:");
        proxy.displayContent(user2);

        proxy.addRole(Role.ADMIN);
        System.out.println("\nSegundo intento de acceso del usuario 2:");
        proxy.displayContent(user2); // Debería permitir el acceso


    }
}
