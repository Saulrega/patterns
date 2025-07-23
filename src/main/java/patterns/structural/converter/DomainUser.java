package patterns.structural.converter;

public class DomainUser {
    private final String name;
    private final int age;

    public DomainUser(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
}
