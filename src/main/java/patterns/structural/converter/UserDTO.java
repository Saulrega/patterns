package patterns.structural.converter;

public class UserDTO {
    private final String fullName;
    private final String ageCategory;

    public UserDTO(String fullName, String ageCategory) {
        this.fullName = fullName;
        this.ageCategory = ageCategory;
    }

    public void print() {
        System.out.println(fullName + " - " + ageCategory);
    }
}
