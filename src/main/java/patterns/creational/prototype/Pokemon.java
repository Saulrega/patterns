package patterns.creational.prototype;

import java.util.ArrayList;

public class Pokemon {
    String name;
    String type;
    int level;
    ArrayList<String> attacks;

    public Pokemon(String name, String type, int level, ArrayList<String> attacks) {
        this.name = name;
        this.type = type;
        this.level = level;
        this.attacks = attacks;
    }

    @Override
    public Pokemon clone(){
        return new Pokemon(this.name,
                this.type,
                this.level,
                new ArrayList<>(this.attacks)
        );
    }

    public void displayInfo(){
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", level=" + level +
                ", attacks=" + attacks +
                '}';
    }
}
