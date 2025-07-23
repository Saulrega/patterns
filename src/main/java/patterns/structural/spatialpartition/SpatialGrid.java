package patterns.structural.spatialpartition;

import java.util.*;

public class SpatialGrid {
    private final int cellSize;
    private final Map<String, GameObject> objects = new HashMap<>();
    private final Map<String, Set<GameObject>> cells = new HashMap<>();

    public SpatialGrid(int cellSize) {
        this.cellSize = cellSize;
    }

    public void addObject(GameObject obj) {
        objects.put(obj.getId(), obj);
        placeInCell(obj);
    }

    public void updateObjectPosition(GameObject obj, int newX, int newY) {
        removeFromCell(obj);
        obj.setPosition(newX, newY);
        placeInCell(obj);
    }

    public Set<GameObject> getNearbyObjects(GameObject obj) {
        String key = getCellKey(obj.getX(), obj.getY());
        return cells.getOrDefault(key, Collections.emptySet());
    }

    private void placeInCell(GameObject obj) {
        String key = getCellKey(obj.getX(), obj.getY());
        cells.computeIfAbsent(key, k -> new HashSet<>()).add(obj);
    }

    private void removeFromCell(GameObject obj) {
        String key = getCellKey(obj.getX(), obj.getY());
        Set<GameObject> set = cells.get(key);
        if (set != null) {
            set.remove(obj);
            if (set.isEmpty()) {
                cells.remove(key);
            }
        }
    }

    private String getCellKey(int x, int y) {
        int cellX = x / cellSize;
        int cellY = y / cellSize;
        return cellX + "," + cellY;
    }
}
