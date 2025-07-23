package patterns.structural.flyweight;

public class Circle implements Shape {
    private final String color;  // Estado compartido (intrínseco)

    public Circle(String color) {
        this.color = color;
    }

    @Override
    public void draw(int x, int y, int radius) {
        System.out.println("Dibujando círculo color " + color +
                " en (" + x + "," + y + ") con radio " + radius);
    }
}
