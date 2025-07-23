package patterns.structural.servant;

public class Circle implements Movable {
    private int x, y;

    @Override
    public void setPosition(int x, int y) {
        this.x = x; this.y = y;
    }

    @Override
    public int getX() { return x; }

    @Override
    public int getY() { return y; }

    public void draw() {
        System.out.println("Dibujando círculo en (" + x + ", " + y + ")");
    }
}
