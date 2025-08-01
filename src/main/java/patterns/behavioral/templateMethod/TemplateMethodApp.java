package patterns.behavioral.templateMethod;

import patterns.behavioral.templateMethod.cleaning.ConferenceRoomCleaning;
import patterns.behavioral.templateMethod.cleaning.HotelRoomCleaning;
import patterns.behavioral.templateMethod.cleaning.OfficeCleaning;
import patterns.behavioral.templateMethod.cleaning.RoomCleaning;
import patterns.behavioral.templateMethod.example.Coffee;
import patterns.behavioral.templateMethod.example.HotBeverage;
import patterns.behavioral.templateMethod.example.Tea;

/**
 * ! Patrón Template Method
 *
 * El patrón Template Method es un patrón de diseño de comportamiento que define el esqueleto de un algoritmo
 * en una operación, delegando algunos pasos a las subclases.
 *
 * Permite que las subclases redefinan ciertos pasos de un algoritmo sin cambiar su estructura.
 *
 * * Es útil cuando se tiene un algoritmo que sigue una secuencia de pasos y se quiere permitir a las subclases
 * * que redefinan algunos de esos pasos.
 *
 * https://refactoring.guru/es/design-patterns/template-method
 */
public class TemplateMethodApp {
    public static void main(String[] args) {
//        System.out.println("Preparando el té: ");
//        HotBeverage tea = new Tea();
//        tea.prepare();
//
//        System.out.println("\nPreparando el café: ");
//        HotBeverage coffee = new Coffee();
//        coffee.prepare();

        System.out.println("Limpieza de una habitación de hotel:");
        RoomCleaning hotelRoom = new HotelRoomCleaning();
        hotelRoom.cleanRoom();

        System.out.println("\nLimpieza de una sala de conferencias:");
        RoomCleaning conferenceRoom = new ConferenceRoomCleaning();
        conferenceRoom.cleanRoom();

        System.out.println("Limpieza de una oficina:");
        RoomCleaning office = new OfficeCleaning();
        office.cleanRoom();
    }
}
