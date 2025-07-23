package patterns.structural.dto;

public class UserDTO {
    private final int id;
    private final String name;

    public UserDTO(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void print() {
        System.out.println("DTO: " + id + " - " + name);
    }
}
