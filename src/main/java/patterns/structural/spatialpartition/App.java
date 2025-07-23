package patterns.structural.spatialpartition;

public class App {
    public static void main(String[] args) {
        SpatialGrid grid = new SpatialGrid(10);

        GameObject player = new GameObject("player", 5, 5);
        GameObject enemy1 = new GameObject("enemy1", 7, 5);
        GameObject enemy2 = new GameObject("enemy2", 50, 50);

        grid.addObject(player);
        grid.addObject(enemy1);
        grid.addObject(enemy2);

        System.out.println("Objetos cercanos al jugador:");
        for (GameObject obj : grid.getNearbyObjects(player)) {
            System.out.println("- " + obj.getId());
        }

        System.out.println("\nMovemos enemy2 cerca del jugador...");
        grid.updateObjectPosition(enemy2, 6, 5);

        System.out.println("Objetos cercanos al jugador ahora:");
        for (GameObject obj : grid.getNearbyObjects(player)) {
            System.out.println("- " + obj.getId());
        }
    }
}
