package patterns.behavioral.mediator;

import patterns.behavioral.mediator.airport.Airplane;
import patterns.behavioral.mediator.airport.Component;
import patterns.behavioral.mediator.airport.ControlTower;
import patterns.behavioral.mediator.airport.Mediator;
import patterns.behavioral.mediator.example.ChatRoom;
import patterns.behavioral.mediator.example.User;

/**
 * ! Patrón mediator
 * Es un patrón de diseño de comportamiento que ayuda a reducir las dependencias desordenadas entre objetos.
 * Este patrón limita la comunicación directa entre ellos, haciendo que solo interactúen a través de un objeto mediador.
 *
 * * Es útil reducir la complejidad de las relaciones entre objetos
 *
 * https://refactoring.guru/es/design-patterns/mediator
 */
public class MediatorApp {
    public static void main(String[] args) {
//        ChatRoom chatRoom = new ChatRoom("Grupo de trabajo");
//
//        User user1 = new User("Saul", chatRoom);
//        User user2 = new User("Pedro", chatRoom);
//        User user3 = new User("Juan", chatRoom);
//
//        user1.sendMessage("Hola a todos");
//        user2.sendMessage("Hola Saul, ¿Cómo estás?");
//        user3.sendMessage("Hola Saul, Juan, ¿Cómo están?");

        Mediator controlTower = new ControlTower();

        Component airplane1 = new Airplane("Vuelo 101", controlTower);
        Component airplane2 = new Airplane("Vuelo 202", controlTower);
        Component airplane3 = new Airplane("Vuelo 303", controlTower);


        // Ejemplo de interacciones
        airplane1.requestIn();
        airplane2.requestOff();
        airplane3.requestIn();
    }
}
