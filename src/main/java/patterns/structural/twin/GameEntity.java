package patterns.structural.twin;

public class GameEntity {
    private int x, y;
    private EntityGraphics graphics;

    public GameEntity(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setGraphics(EntityGraphics graphics) {
        this.graphics = graphics;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
        System.out.println("Entidad movida a (" + x + "," + y + ")");
        graphics.update(x, y);
    }

    public int getX() { return x; }
    public int getY() { return y; }
}
