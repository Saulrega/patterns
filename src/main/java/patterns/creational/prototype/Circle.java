package patterns.creational.prototype;

public class Circle extends Shape {
    private int radius;

    public Circle(String color, int radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Dibujo un círculo de color " + color + " y radio " + radius);
    }
}
