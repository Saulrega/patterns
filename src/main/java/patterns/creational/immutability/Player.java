package patterns.creational.immutability;

public class Player {
    private final String name;
    private final int score;
    private final int level;

    public Player(String name, int score, int level) {
        this.name = name;
        this.score = score;
        this.level = level;
    }

    public Player copyWith(String name, int score, int level){
        return new Player(
                name != null ? name: this.name,
                score > 0? score: this.score,
                level > 0? level: this.level
        );
    }

    public void displayState(){
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "name='" + name +
                ",\nscore=" + score +
                ",\nlevel=" + level;
    }
}
