package patterns.behavioral.state;

import patterns.behavioral.state.doors.AutomaticDoor;
import patterns.behavioral.state.example.VendingMachine;

import java.util.Scanner;

/**
 * ! Patrón State
 * Este patrón permite a un objeto cambiar su comportamiento cuando su estado interno cambia.
 *
 * * Es útil cuando un objeto tiene un comportamiento que depende de su estado
 * * y debe cambiar su comportamiento en tiempo de ejecución dependiendo de ese estado.
 *
 * https://refactoring.guru/es/design-patterns/state
 */
public class StateApp {

    public static void main(String[] args) throws InterruptedException {
//        VendingMachine vendingMachine = new VendingMachine();
//
//        String selectedOption = "4";
//
//        Scanner scanner = new Scanner(System.in);
//
//        do {
//            System.out.println("Selecciona una opción: " + vendingMachine.getStateName() +
//                    "\n1. Insertar dinero" +
//                    "\n2. Seleccionar producto" +
//                    "\n3. Dispensar producto" +
//                    "\n4. Salir" +
//                    "\nOpción:");
//
//            selectedOption = scanner.next();
//
//            switch (selectedOption){
//                case "1":
//                    vendingMachine.insertMoney();
//                    break;
//                case "2":
//                    vendingMachine.selectProduct();
//                    break;
//                case "3":
//                    vendingMachine.dispenseProduct();
//                    break;
//                case "4":
//                    System.out.println("Saliendo de sistema");
//                    break;
//                default:
//                    System.out.println("Opcion no valida");
//                    break;
//            }
//            Thread.sleep(3000);
//        } while (!selectedOption.equals("4"));


        AutomaticDoor door = new AutomaticDoor();

        String selectedOption = "3";
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Estado actual: " + door.getStateName());

            System.out.println(
            "1. Abrir puerta" +
            "\n2. Cerrar puerta" +
            "\n3. Salir" +

            "\n\nSelecciona una opción:");
            selectedOption = scanner.next();

            switch (selectedOption) {
                case "1":
                    door.open();
                    break;
                case "2":
                    door.close();
                    break;
                case "3":
                    System.out.println("Saliendo del simulador...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

            Thread.sleep(500);
        } while (!selectedOption.equals("3"));

    }
}
