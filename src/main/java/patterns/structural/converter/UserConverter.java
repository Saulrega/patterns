package patterns.structural.converter;

public class UserConverter implements Converter<DomainUser, UserDTO> {
    @Override
    public UserDTO convert(DomainUser user) {
        String name = user.getName();
        String category = user.getAge() < 18 ? "Menor" : "Adulto";
        return new UserDTO(name, category);
    }
}
