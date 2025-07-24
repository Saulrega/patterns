package patterns.creational.abstractFactory;

/**
 * ! Abstract Factory:
 * Es un patrón de diseño que permite crear familias de objetos relacionados sin especificar sus clases concretas.
 *
 * En lugar de crear objetos individuales directamente, creamos fábricas que producen un conjunto de objetos relacionados.
 *
 * Es útil cuando necesitas crear objetos que son parte de una familia y quieres asegurarte de que estos objetos
 * se complementen entre sí.
 *
 * https://refactoring.guru/es/design-patterns/abstract-factory
 */

import patterns.creational.abstractFactory.example.FastFoodRestaurantFactory;
import patterns.creational.abstractFactory.example.HealthyRestaurantFactory;
import patterns.creational.abstractFactory.example.RestaurantFactory;
import patterns.creational.abstractFactory.vehicles.ElectricVehicleFactory;
import patterns.creational.abstractFactory.vehicles.GasVehicleFactory;
import patterns.creational.abstractFactory.vehicles.VehicleFactory;

/**
 *  El propósito del Abstract Factory es crear familias de objetos relacionados (en este caso, hamburguesas y bebidas)
 *  sin especificar las clases concretas de cada uno de esos objetos en el código principal.
 */

public class AbstractFactoryApp {
    public static void main(String[] args) {
        System.out.println("Regular menu: ");
        menu(new FastFoodRestaurantFactory());
        System.out.println("----------------");

        System.out.println("Healthy menu: ");
        menu(new HealthyRestaurantFactory());
        System.out.println("----------------");

        System.out.println("Vehículo eléctrico");
        createVehicle(new ElectricVehicleFactory());
        System.out.println("----------------");

        System.out.println("Vehículo a combustión");
        createVehicle(new GasVehicleFactory());
    }

    public static void menu(RestaurantFactory factory){
        factory.createHamburger().prepare();
        factory.createDrink().pour();
    }

    public static void createVehicle(VehicleFactory factory) {
        factory.createVehicle().assemble();
        factory.createEngine().start();
    }
}
