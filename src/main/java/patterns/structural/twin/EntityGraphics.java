package patterns.structural.twin;

public class EntityGraphics {
    private GameEntity entity;

    public EntityGraphics(GameEntity entity) {
        this.entity = entity;
    }

    public void update(int x, int y) {
        // Actualiza representación gráfica
        System.out.println("Actualizando gráficos en (" + x + "," + y + ")");
    }

    public void render() {
        System.out.println("Renderizando entidad en (" + entity.getX() + "," + entity.getY() + ")");
    }
}
