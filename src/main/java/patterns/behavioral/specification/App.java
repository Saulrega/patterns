package patterns.behavioral.specification;

public class App {
    public static void main(String[] args) {
        Cliente juan = new Cliente("Juan", 20, false);
        Cliente ana = new Cliente("Ana", 17, true);
        Cliente carla = new Cliente("Carla", 22, true);

        Specification<Cliente> esMayor = new EsMayorDeEdadSpecification();
        Specification<Cliente> esPremium = new EsClientePremiumSpecification();

        Specification<Cliente> puedeAcceder = esMayor.and(esPremium);

        evaluar(juan, puedeAcceder);  // false
        evaluar(ana, puedeAcceder);   // false
        evaluar(carla, puedeAcceder); // true
    }

    private static void evaluar(Cliente cliente, Specification<Cliente> spec) {
        System.out.println("👤 " + cliente.getNombre() + " puede acceder? " + spec.esSatisfechaPor(cliente));
    }
}

