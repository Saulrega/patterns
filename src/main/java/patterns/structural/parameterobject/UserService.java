package patterns.structural.parameterobject;

public class UserService {
    public void searchUsers(UserSearchParams params) {
        System.out.println("Buscando usuarios con:");
        System.out.println("- Nombre: " + params.getName());
        System.out.println("- Edad mínima: " + params.getMinAge());
        System.out.println("- Edad máxima: " + params.getMaxAge());
        System.out.println("- País: " + params.getCountry());
        // Aquí iría lógica real de búsqueda en DB o lista
    }
}
