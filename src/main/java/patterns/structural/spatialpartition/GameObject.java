package patterns.structural.spatialpartition;

public class GameObject {
    private final String id;
    private int x, y;

    public GameObject(String id, int x, int y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getId() { return id; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
