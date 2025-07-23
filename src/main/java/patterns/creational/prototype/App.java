package patterns.creational.prototype;

public class App {
    public static void main(String[] args) {
        Circle originalCircle = new Circle("Rojo", 10);
        Circle clonedCircle = (Circle) originalCircle.clone();

        Rectangle originalRect = new Rectangle("Azul", 20, 30);
        Rectangle clonedRect = (Rectangle) originalRect.clone();

        System.out.println("Originales:");
        originalCircle.draw();
        originalRect.draw();

        System.out.println("\nClones:");
        clonedCircle.draw();
        clonedRect.draw();
    }
}
