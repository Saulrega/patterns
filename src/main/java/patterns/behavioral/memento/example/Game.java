package patterns.behavioral.memento.example;

public class Game {

    private int level = 1;
    private int health = 100;
    private String  position = "Inicio";

    public Game() {
        System.out.println("Jugador en el nivel  " + this.level +
                " salud: " + this.health +
                " posición: " + this.position
        );
    }

    public GameMemento save(){
        return new GameMemento(this.level, this.health, this.position);
    }

    public void play(int level, int health, String position) {
        this.level = level;
        this.health = health;
        this.position = position;

        System.out.println("Jugando en el nivel  " + this.level +
                " salud: " + this.health +
                " posición: " + this.position
        );
    }

    public void restore(GameMemento memento){
        this.level = memento.getLevel();
        this.health = memento.getHealth();
        this.position = memento.getPosition();

        System.out.println("Progreso restaurado: " +
                "Restauración en el nivel  " + this.level +
                " salud: " + this.health +
                " posición: " + this.position
        );
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public String  getPosition() {
        return position;
    }
}
