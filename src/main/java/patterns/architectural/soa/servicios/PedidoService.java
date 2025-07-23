package patterns.architectural.soa.servicios;

import patterns.architectural.soa.core.Servicio;

public class PedidoService implements Servicio {
    public String getNombre() {
        return "pedidos";
    }

    public void ejecutar() {
        System.out.println("📦 Servicio de Pedidos ejecutado");
    }
}
