package patterns.behavioral.specification;

public class EsMayorDeEdadSpecification implements Specification<Cliente> {
    @Override
    public boolean esSatisfechaPor(Cliente cliente) {
        return cliente.getEdad() >= 18;
    }
}

