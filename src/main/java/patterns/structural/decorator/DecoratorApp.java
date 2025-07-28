package patterns.structural.decorator;


import patterns.structural.decorator.characters.*;
import patterns.structural.decorator.characters.Character;

/**
 * ! Patrón decorador
 * Es un patrón de diseño estructural que permite añadir funcionalidades a objetos, colocando
 * estos objetos dentro de objetos encapsuladores especiales que contienen estas funcionalidades.
 *
 * * Es útil cuando necesitas añadir funcionalidades a objetos de manera dinámica y flexible.
 *
 * https://refactoring.guru/es/design-patterns/decorator
 */
public class DecoratorApp {
    public static void main(String[] args) {
//        Notification notification = new BasicNotification();
//        notification = new EmailDecorator(notification);
//        notification = new SMSDecorator(notification);
//
//        notification.send("Alerta de sistema!");


        // Crear un personaje básico
        Character character = new BasicCharacter();
        System.out.println("----------------");
        System.out.println("Personaje inicial: " + character.getDescription());
        System.out.println("Estadísticas:" + character.getStats());

        // Añadir un casco al personaje
        character = new HelmetDecorator(character);
        System.out.println("----------------");
        System.out.println("Con Casco: " + character.getDescription());
        System.out.println("Estadísticas: " + character.getStats());

        // Añadir un escudo al personaje
        character = new ShieldDecorator(character);
        System.out.println("----------------");
        System.out.println("Con Escudo: " + character.getDescription());
        System.out.println("Estadísticas: " + character.getStats());

        // Añadir una espada al personaje
        character = new SwordDecorator(character);
        System.out.println("----------------");
        System.out.println("Con Espada: " + character.getDescription());
        System.out.println("Estadísticas:" + character.getStats());

        character = new RingDecorator(character);
        System.out.println("----------------");
        System.out.println("Con Anillo:" + character.getDescription());
        System.out.println("Estadísticas: " + character.getStats());

    }

}
