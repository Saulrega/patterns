package patterns.behavioral.visitor;

public class CalculadoraImpuestos implements Visitante {
    @Override
    public void visitar(Producto producto) {
        double impuesto = producto.precio * 0.16;
        System.out.println("🧾 Impuesto de producto " + producto.nombre + ": $" + impuesto);
    }

    @Override
    public void visitar(Servicio servicio) {
        double impuesto = servicio.horas * servicio.tarifa * 0.10;
        System.out.println("🧾 Impuesto de servicio " + servicio.descripcion + ": $" + impuesto);
    }
}

