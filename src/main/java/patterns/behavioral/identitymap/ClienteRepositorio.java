package patterns.behavioral.identitymap;

public class ClienteRepositorio {
    private final MapaIdentidad mapa = new MapaIdentidad();

    public Cliente obtenerCliente(int id) {
        if (mapa.contiene(id)) {
            System.out.println("✅ Obtenido desde cache.");
            return mapa.obtener(id);
        }

        System.out.println("🗄️ Cargando desde base de datos...");
        Cliente cliente = new Cliente(id, "Cliente #" + id);
        mapa.registrar(cliente);
        return cliente;
    }
}

