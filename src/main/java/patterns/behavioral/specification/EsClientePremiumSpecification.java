package patterns.behavioral.specification;

public class EsClientePremiumSpecification implements Specification<Cliente> {
    @Override
    public boolean esSatisfechaPor(Cliente cliente) {
        return cliente.esPremium();
    }
}

