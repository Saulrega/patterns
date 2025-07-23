package patterns.behavioral.visitor;

public class GeneradorPDF implements Visitante {
    @Override
    public void visitar(Producto producto) {
        System.out.println("📄 [PDF] Producto: " + producto.nombre + ", Precio: $" + producto.precio);
    }

    @Override
    public void visitar(Servicio servicio) {
        System.out.println("📄 [PDF] Servicio: " + servicio.descripcion + ", Total: $" + (servicio.horas * servicio.tarifa));
    }
}

