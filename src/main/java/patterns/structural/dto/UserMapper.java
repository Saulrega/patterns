package patterns.structural.dto;

public class UserMapper {
    public static UserDTO toDTO(UserEntity entity) {
        return new UserDTO(entity.getId(), entity.getName());
    }
}
