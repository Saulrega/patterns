package patterns.behavioral.clientsession;

public class SesionCliente {
    private final Cliente cliente;
    private boolean autenticado;

    public SesionCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void autenticar(String password) {
        // Lógica simplificada para demo
        if ("1234".equals(password)) {
            autenticado = true;
            System.out.println("✅ Cliente autenticado.");
        } else {
            throw new SecurityException("❌ Contraseña incorrecta");
        }
    }

    public void realizarTransferencia(Cliente destino, double monto) {
        if (!autenticado) {
            throw new IllegalStateException("Sesión no autenticada");
        }

        cliente.retirar(monto);
        destino.depositar(monto);
        System.out.println("💸 Transferencia de $" + monto + " de " + cliente.getNombre() + " a " + destino.getNombre());
    }

    public Cliente getCliente() {
        return cliente;
    }
}

