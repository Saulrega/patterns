package patterns.structural.flyweight;

public class App {
    private static final String[] colors = {"Rojo", "Verde", "Azul", "Negro", "Blanco"};

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            String color = colors[i % colors.length];
            Shape circle = ShapeFactory.getCircle(color);
            circle.draw(i * 10, i * 20, 5);
        }
    }
}
