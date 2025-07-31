package patterns.behavioral.memento.example;

public class GameMemento {

    private final int level;
    private final int health;
    private final String position;

    public GameMemento(int level, int health, String position) {
        this.level = level;
        this.health = health;
        this.position = position;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public String getPosition() {
        return position;
    }
}
