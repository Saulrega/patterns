package patterns.structural.flyweight;

import patterns.structural.flyweight.example.Coordinates;
import patterns.structural.flyweight.example.LocationFactory;
import patterns.structural.flyweight.example.MapLocation;
import patterns.structural.flyweight.shooting.BulletTypeFactory;
import patterns.structural.flyweight.shooting.ShootingSystem;

import java.util.ArrayList;

/**
 * ! Patrón Flyweight
 * Es un patrón de diseño estructural que nos permite usar objetos compartidos
 * para soportar eficientemente grandes cantidades de objetos.
 *
 * * Es útil cuando necesitamos una gran cantidad de objetos y queremos reducir
 * * la cantidad de memoria que utilizan.
 *
 * https://refactoring.guru/es/design-patterns/flyweight
 */
public class FlyWeightApp {

    public static void main(String[] args) {

//        LocationFactory factory = new LocationFactory();
//        ArrayList<MapLocation> locations = new ArrayList<>();
//
//        locations.add(new MapLocation(new Coordinates(10, 20), factory.getLocationIcon("hospital")));
//        locations.add(new MapLocation(new Coordinates(20, 40), factory.getLocationIcon("hospital")));
//        locations.add(new MapLocation(new Coordinates(30, 60), factory.getLocationIcon("hospital")));
//
//        locations.add(new MapLocation(new Coordinates(35, 65), factory.getLocationIcon("parque")));
//        locations.add(new MapLocation(new Coordinates(35, 65), factory.getLocationIcon("parque")));
//        locations.add(new MapLocation(new Coordinates(35, 65), factory.getLocationIcon("parque")));
//
//        locations.forEach(MapLocation::display);


        BulletTypeFactory factory = new BulletTypeFactory();
        ShootingSystem shootingSystem = new ShootingSystem(factory);

        // Disparar varias balas de diferentes tipos
        shootingSystem.shoot(10, 20, 0, "Pistola", 10, "Gris");
        shootingSystem.shoot(15, 25, 90, "Escopeta", 20, "Rojo");
        shootingSystem.shoot(20, 30, 180, "Rifle", 15, "Verde");
        shootingSystem.shoot(10, 20, 45, "Pistola", 10, "Gris");
        shootingSystem.shoot(25, 35, 270, "Escopeta", 20, "Rojo");

        System.out.println(
                "Total de balas disparadas: " + shootingSystem.getBulletCount());

    }




}
