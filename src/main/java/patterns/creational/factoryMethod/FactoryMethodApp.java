package patterns.creational.factoryMethod;

import patterns.creational.factoryMethod.reports.InventoryReportFactory;
import patterns.creational.factoryMethod.reports.ReportFactory;
import patterns.creational.factoryMethod.reports.SalesReportFactory;

import java.util.Scanner;

/**
 * ! Factory Method:
 * El patrón Factory Method permite crear objetos sin especificar la clase exacta del objeto que se creará.
 *
 * En lugar de eso, delegamos la creación de objetos a subclases o métodos que encapsulan esta lógica.
 *
 * Es útil cuando una clase no puede anticipar la clase de objetos que debe crear.
 *
 * https://refactoring.guru/es/design-patterns/factory-method
 *
 */
public class FactoryMethodApp {

    public static void main(String[] args) {
//        Restaurant restaurant;
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("What type of hamburger do you want? (chicken/beef/bean)");
//        String burgerType = scanner.nextLine();
//
//        switch (burgerType){
//            case "chicken":
//                restaurant = new ChickenRestaurant();
//                break;
//            case "beef":
//                restaurant = new BeefRestaurant();
//                break;
//            case "bean":
//                restaurant = new BeanRestaurant();
//                break;
//            default:
//                throw new Error();
//        }
//
//        restaurant.orderHamburger();

        ReportFactory reportFactory;
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Qué tipo de reporte quieres generar? (sales/inventory)");
        String reportType = scanner.nextLine();

        switch (reportType){
            case "sales":
                reportFactory = new SalesReportFactory();
                break;
            case "inventory":
                reportFactory = new InventoryReportFactory();
                break;
            default:
                throw new Error();
        }

        reportFactory.generateReport();
    }


}
