package patterns.structural.servant;

public class App {
    public static void main(String[] args) {
        Circle circle = new Circle();
        Square square = new Square();

        MovementServant servant = new MovementServant();

        circle.setPosition(0, 0);
        square.setPosition(5, 5);

        circle.draw();
        square.draw();

        servant.moveTo(circle, 10, 20);
        servant.moveTo(square, 15, 25);

        circle.draw();
        square.draw();
    }
}
