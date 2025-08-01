package patterns.behavioral.visitor;

import patterns.behavioral.visitor.example.*;
import patterns.behavioral.visitor.vehicles.*;

import java.util.ArrayList;
import java.util.List;

/**
 * !Patrón Visitor
 *
 * El patrón Visitor es un patrón de diseño de comportamiento que te permite separar algoritmos de los objetos sobre
 * los que operan.
 *
 * * Es útil cuando necesitas añadir nuevas operaciones a clases estables sin cambiar su código.
 *
 * https://refactoring.guru/es/design-patterns/visitor
 */
public class VisitorApp {
    public static void main(String[] args) {
//        List<Attraction> attractions = new ArrayList<>();
//        attractions.add(new RollerCoaster());
//        attractions.add(new HauntedHouse());
//        attractions.add(new FerrisWheel());
//
//        System.out.println("Precio por cada atracción");
//        attractions.forEach(attraction ->
//                System.out.println(attraction.getName() + " precio: " + attraction.getPrice()));
//
//        System.out.println("\nVisitante niño:");
//        ChildVisitor childVisitor = new ChildVisitor();
//        attractions.forEach(attraction -> attraction.accept(childVisitor));
//
//        System.out.println("\nVisitante adulto:");
//        AdultVisitor adultVisitor = new AdultVisitor();
//        attractions.forEach(attraction -> attraction.accept(adultVisitor));
//
//
//        System.out.println("\nVisitante adulto mayor:");
//        SeniorVisitor seniorVisitor = new SeniorVisitor();
//        attractions.forEach(attraction -> attraction.accept(seniorVisitor));

        List<Vehicle> vehicles = new ArrayList<>(); 
        vehicles.add(new Car(2018, 50_000));
        vehicles.add(new Motorcycle(2015, 30_000));
        vehicles.add(new Truck(2012, 250_000, 20));
  

        System.out.println("\nCalculando costos de mantenimiento:");
        MaintenanceCostVisitor maintenanceVisitor = new MaintenanceCostVisitor();
        vehicles.forEach((vehicle) -> vehicle.accept(maintenanceVisitor));

        System.out.println("\nVerificando emisiones:");
        EmissionCheckVisitor emissionVisitor = new EmissionCheckVisitor();
        vehicles.forEach((vehicle) -> vehicle.accept(emissionVisitor));

     }
}
