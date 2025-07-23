package patterns.structural.twin;

public class App {
    public static void main(String[] args) {
        GameEntity entity = new GameEntity(0, 0);
        EntityGraphics graphics = new EntityGraphics(entity);

        entity.setGraphics(graphics);

        entity.move(5, 5);
        graphics.render();

        entity.move(-2, 3);
        graphics.render();
    }
}
