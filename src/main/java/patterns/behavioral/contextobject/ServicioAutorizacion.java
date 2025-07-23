package patterns.behavioral.contextobject;

public class ServicioAutorizacion {
    public void autorizar(Contexto contexto) {
        if ("ADMIN".equals(contexto.getRol())) {
            System.out.println("✅ Acceso autorizado para " + contexto.getUsuario());
        } else {
            System.out.println("❌ Acceso denegado para " + contexto.getUsuario());
        }
    }
}

