package patterns.structural.converter;

public class App {
    public static void main(String[] args) {
        DomainUser user = new DomainUser("Julián", 22);
        Converter<DomainUser, UserDTO> converter = new UserConverter();

        UserDTO dto = converter.convert(user);
        dto.print();
    }
}
