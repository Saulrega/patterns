package patterns.behavioral.chainResponsibility;

import patterns.behavioral.chainResponsibility.example.AdvancedSupport;
import patterns.behavioral.chainResponsibility.example.BasicSupport;
import patterns.behavioral.chainResponsibility.example.ExpertSupport;
import patterns.behavioral.chainResponsibility.permissions.Director;
import patterns.behavioral.chainResponsibility.permissions.Manager;
import patterns.behavioral.chainResponsibility.permissions.Supervisor;

/**
 * ! Patron Chain of Responsibility
 * Es un patrón de diseño de comportamiento que te permite pasar solicitudes a lo largo de una cadena de manejadores.
 *
 * * Es útil cuando se necesita procesar datos de diferentes maneras, pero no se sabe de antemano qué tipo de
 * procesamiento se necesita o en qué orden pero se sabe que se necesita procesar en una secuencia.
 *
 * https://refactoring.guru/es/design-patterns/chain-of-responsibility
 */
public class ChainOfResponsibilityApp {

    public static void main(String[] args) {
//        BasicSupport basicSupport = new BasicSupport();
//        AdvancedSupport advancedSupport = new AdvancedSupport();
//        ExpertSupport expertSupport = new ExpertSupport();
//
//        basicSupport.setNext(advancedSupport).setNext(expertSupport);
//
//        basicSupport.handle("expert");

        Supervisor supervisor = new Supervisor();
        Manager manager = new Manager();
        Director director = new Director();

        // Configurar la cadena de responsabilidad
        supervisor.setNext(manager).setNext(director);

        // Probar diferentes solicitudes de compra
        System.out.println("Solicitud de compra de $500:");
        supervisor.approveRequest(500);

        System.out.println("\nSolicitud de compra de $3000:");
        supervisor.approveRequest(3000);

        System.out.println("\nSolicitud de compra de $7000:");
        supervisor.approveRequest(7000);

    }
}
