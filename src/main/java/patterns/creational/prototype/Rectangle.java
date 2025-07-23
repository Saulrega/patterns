package patterns.creational.prototype;

public class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle(String color, int width, int height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Dibujo un rectángulo de color " + color + " de " + width + "x" + height);
    }
}
