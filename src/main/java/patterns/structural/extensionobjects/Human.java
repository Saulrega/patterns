package patterns.structural.extensionobjects;

public class Human extends Entity {
    private final String name;

    public Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
