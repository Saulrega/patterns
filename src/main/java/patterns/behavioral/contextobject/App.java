package patterns.behavioral.contextobject;

public class App {
    public static void main(String[] args) {
        Contexto contexto = new Contexto("lucas", "ADMIN", "192.168.0.1");

        ServicioAutenticacion auth = new ServicioAutenticacion();
        ServicioAutorizacion autor = new ServicioAutorizacion();
        ServicioAuditoria audit = new ServicioAuditoria();

        auth.autenticar(contexto);
        autor.autorizar(contexto);
        audit.registrarAcceso(contexto);
    }
}

