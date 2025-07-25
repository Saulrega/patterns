package patterns.creational.prototype;

import java.util.ArrayList;

/**
 * ! Patrón Prototype:

 * Es un patrón de diseño creacional que nos permite copiar objetos existentes sin hacer
 * que el código dependa de sus clases.
 *
 * * Es útil cuando queremos duplicar el contenido, el título y el autor de un documento,
 * por ejemplo o cualquier objeto complejo.
 *
 * https://refactoring.guru/es/design-patterns/prototype
 */

public class PrototypeApp {
    public static void main(String[] args) {
        Document document1 = new Document("Cotización", "500 dólares", "Saúl");
//
//        Document document2 = document1.clone();
//        document2.title = "Nueva cotización";
//        System.out.println(document1);
//        document1.displayInfo();
//        System.out.println(document2);
//        document2.displayInfo();

        ArrayList<String> attacks = new ArrayList<>();
        attacks.add("Llamarada");
        attacks.add("Arañazo");

        Pokemon basePokemon = new Pokemon("Charmander", "Fuego", 1, attacks);
        Pokemon clone1 = basePokemon.clone();
        clone1.name = "Charmeleon";
        clone1.level = 16;
        clone1.attacks.add("Lanzallamas");

        basePokemon.displayInfo();
        clone1.displayInfo();
    }
}
