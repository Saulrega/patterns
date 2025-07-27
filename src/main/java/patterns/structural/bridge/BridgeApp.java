package patterns.structural.bridge;


import patterns.structural.bridge.example.AxeAttack;
import patterns.structural.bridge.example.SwordAttack;
import patterns.structural.bridge.example.Warrior;
import patterns.structural.bridge.notifications.*;

/**
 * ! Patrón Bridge
 * Este patrón nos permite desacoplar una abstracción de su implementación,
 * de tal forma que ambas puedan variar independientemente.
 *
 * * Es útil cuando se tienen múltiples implementaciones de una abstracción
 * * Se puede utilizar para separar la lógica de negocio de la lógica de presentación
 * * Se puede utilizar para separar la lógica de la interfaz de usuario también.
 *
 * https://refactoring.guru/es/design-patterns/bridge
 */
public class BridgeApp {
    public static void main(String[] args) {
        Warrior warrior = new Warrior(new SwordAttack());
        warrior.performAbility();

        warrior.setAbility(new AxeAttack());
        warrior.performAbility();


        AlertNotification alertNotification = new AlertNotification(new EmailChannel());

        System.out.println("-------");
        alertNotification.notify("Alerta de seguridad: Se ha detectado un acceso no autorizado.");
        System.out.println("-------");

        alertNotification.addChannel(new SMSChannel());
        alertNotification.notify("Alerta de seguridad: Se ha detectado un acceso no autorizado.");
        System.out.println("-------");

        ReminderNotification reminderNotification = new ReminderNotification(new SMSChannel());

        reminderNotification.notify("Recordatorio: Tu cita con el médico es mañana a las 10:00 a.m.");
        System.out.println("-------");

        reminderNotification.addChannel(new PushNotificationChannel());
        reminderNotification.notify("Recordatorio: Tu cita con el médico es mañana a las 10:00 a.m.");
        System.out.println("-------");

        PushNotification pushNotification = new PushNotification(new PushNotificationChannel());
        pushNotification.notify("Nueva actualización disponible. Haz clic para instalar.");
        System.out.println("-------");

    }
}
