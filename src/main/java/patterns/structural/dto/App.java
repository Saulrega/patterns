package patterns.structural.dto;

public class App {
    public static void main(String[] args) {
        UserEntity entity = new UserEntity(1, "Micaela", "123456");
        UserDTO dto = UserMapper.toDTO(entity);
        dto.print();  // Muestra solo los datos necesarios
    }
}
