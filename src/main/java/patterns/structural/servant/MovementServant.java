package patterns.structural.servant;

public class MovementServant {
    public void moveTo(Movable obj, int newX, int newY) {
        System.out.println("Moviendo objeto de (" + obj.getX() + ", " + obj.getY() + ") a (" + newX + ", " + newY + ")");
        obj.setPosition(newX, newY);
    }
}
