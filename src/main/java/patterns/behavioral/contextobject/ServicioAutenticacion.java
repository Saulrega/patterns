package patterns.behavioral.contextobject;

public class ServicioAutenticacion {
    public void autenticar(Contexto contexto) {
        System.out.println("🔐 Autenticando usuario: " + contexto.getUsuario() + " desde IP: " + contexto.getIp());
    }
}
