package patterns.architectural.soa.servicios;

import patterns.architectural.soa.core.Servicio;

public class ClienteService implements Servicio {
    public String getNombre() {
        return "clientes";
    }

    public void ejecutar() {
        System.out.println("👤 Servicio de Clientes ejecutado");
    }
}
