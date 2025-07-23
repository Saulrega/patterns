package patterns.structural.dto;

public class UserEntity {
    private int id;
    private String name;
    private String password; // sensible, no se expone en el DTO

    public UserEntity(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPassword() { return password; }
}
