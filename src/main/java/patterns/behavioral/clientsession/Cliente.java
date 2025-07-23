package patterns.behavioral.clientsession;

public class Cliente {
    private final int id;
    private final String nombre;
    private double saldo;

    public Cliente(int id, String nombre, double saldo) {
        this.id = id;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getSaldo() { return saldo; }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
        } else {
            throw new IllegalArgumentException("Fondos insuficientes");
        }
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    @Override
    public String toString() {
        return nombre + " (saldo: $" + saldo + ")";
    }
}

