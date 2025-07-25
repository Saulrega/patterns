package patterns.creational.singleton;

/**
 * ! Singleton:
 * Es un patrón de diseño creacional que garantiza que una clase
 * tenga una única instancia y proporciona un punto de acceso global a ella.
 *
 * Es útil cuando necesitas controlar el acceso a una única instancia
 * de una clase, como por ejemplo, en un objeto de base de datos o en un
 * objeto de configuración.
 *
 * https://refactoring.guru/es/design-patterns/singleton
 */
public class SingletonApp {
    public static void main(String[] args) {
//        DragonBalls dragonBalls = DragonBalls.getInstance();
//
//        dragonBalls.collectBall();
//        dragonBalls.collectBall();
//        dragonBalls.collectBall();
//
//        DragonBalls dragonBalls1 = DragonBalls.getInstance();
//        dragonBalls1.collectBall();
//        dragonBalls1.collectBall();
//        dragonBalls1.collectBall();
//        dragonBalls1.collectBall();
//
//        dragonBalls.summonShenlong();
//
//        dragonBalls1.summonShenlong();


        DatabaseConnection db1 = DatabaseConnection.getInstance();
        db1.connect();

        DatabaseConnection db2 = DatabaseConnection.getInstance();
        db2.connect();

        System.out.println("Son iguales: " + (db1 == db2));

        db1.disconnect();

        db2.connect();

        ConfigManager configManager = ConfigManager.INSTANCE;

        configManager.setConfig("apiUrl", "http://localhost:8080");
        configManager.setConfig("timeout", "2000ms");
        configManager.setConfig("apiKey", "dasnfi8w3uy");

        System.out.println("Config timeout: " + configManager.getConfig("timeout"));
        System.out.println("Config general: " + configManager.getAllConfig());

        ConfigManager configManager2 = ConfigManager.INSTANCE;

        System.out.println("Config general: " + configManager2.getAllConfig());

    }
}
